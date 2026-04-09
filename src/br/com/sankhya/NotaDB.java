package br.com.sankhya;

import java.math.BigInteger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import br.com.sankhya.entitites.BioCab;
import br.com.sankhya.entitites.BioIte;

/**
 * Classe reconstruída a partir do .jar e de uma versão antiga de referência.
 * Adaptada para o projeto atual, sem dependência de Jape/NativeSql.
 */
public class NotaDB {

    private NotaDB() {
    }

    public static Boolean verificaLib(Connection conn, BigInteger nunota) {
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            st = conn.prepareStatement(
                    "SELECT COUNT(1) AS QTD " +
                    "FROM TSILIB " +
                    "WHERE NUCHAVE = ? " +
                    "AND (DHLIB IS NULL OR REPROVADO = 'S' OR VLRLIBERADO < VLRATUAL) " +
                    "AND CODUSULIB <> 10000");

            st.setInt(1, nunota.intValue());
            rs = st.executeQuery();

            if (rs.next()) {
                return rs.getInt("QTD") == 0;
            }

            return false;
        } catch (SQLException e) {
            DevUtil.log("Erro em verificaLib: " + e.getMessage());
            return false;
        } finally {
            close(rs, st);
        }
    }

    public static void salvaresp(Connection conn, BigInteger nucot, String xml, String resposta,
            String nuresp, Integer codusu) {
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            Integer seq = 1;

            st = conn.prepareStatement(
                    "SELECT ISNULL((SELECT MAX(SEQUENCIA) + 1 FROM AD_LOGRESPBIONEXO WHERE NUCOT = ?), 1)");
            st.setInt(1, nucot.intValue());
            rs = st.executeQuery();

            if (rs.next()) {
                seq = rs.getInt(1);
            }

            close(rs, st);

            st = conn.prepareStatement(
                    "INSERT INTO AD_LOGRESPBIONEXO " +
                    "(NUCOT, SEQUENCIA, DHENVIO, [XML], CODUSUENV, XMLRESP, CODRESP) " +
                    "VALUES (?, ?, GETDATE(), ?, ?, ?, ?)");

            st.setInt(1, nucot.intValue());
            st.setInt(2, seq);
            st.setString(3, xml);
            st.setInt(4, codusu);
            st.setString(5, resposta);
            st.setInt(6, Integer.parseInt(nuresp));

            st.executeUpdate();

            DevUtil.log("Resposta gravada com sucesso. NUCOT=" + nucot + ", SEQ=" + seq);
        } catch (Exception e) {
            DevUtil.log("Erro em salvaresp: " + e.getMessage());
            e.printStackTrace();
        } finally {
            close(rs, st);
        }
    }

    public static BioCab getNota(Connection conn, BigInteger nunota) {
        PreparedStatement st = null;
        ResultSet rs = null;

        PreparedStatement st2 = null;
        ResultSet rs2 = null;

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            st = conn.prepareStatement(
                    "SELECT TOP 1 " +
                    "    BIOCAB.NUCOT, " +
                    "    BIOCAB.CNPJHOSP, " +
                    "    CONVERT(NUMERIC(10,2), CAB.VLRNOTA) AS VLRNOTA, " +
                    "    CONVERT(VARCHAR, DATEADD(DAY, 3, BIOCAB.DHVENC), 103) AS DHVENC, " +
                    "    BIOCAB.CONTATOPARC, " +
                    "    BIOCAB.ENDENTREGA, " +
                    "    BIOTPV.CODTPV, " +
                    "    CASE " +
                    "        WHEN CAB.AD_MODFRETE IN " +
                    "        ('aer', 'Motoboy', 'PAC pago', 'Portador', 'Sedex Cob', 'Sedex pg', 'Sedex10pg', 'Sedex12pg', 'Servecopg', 'Servexpg', 'Transpor') " +
                    "        THEN 'FOB' ELSE 'CIF' " +
                    "    END AS FRETE, " +
                    "    USU.EMAIL, " +
                    "    USU.AD_RAMAL " +
                    "FROM AD_COTBIOCAB BIOCAB " +
                    "INNER JOIN TGFCAB CAB ON CAB.AD_CODCOTACAOBIONEXO = BIOCAB.NUCOT " +
                    "LEFT JOIN AD_TPVBIONEXO BIOTPV ON BIOTPV.CODTIPVENDA = CAB.CODTIPVENDA " +
                    "INNER JOIN TSIUSU USU ON USU.CODVEND = CAB.CODVEND AND USU.DTLIMACESSO IS NULL " +
                    "WHERE CAB.NUNOTA = ?");

            st.setInt(1, nunota.intValue());
            rs = st.executeQuery();

            if (!rs.next()) {
                return null;
            }

            BigInteger nucot = rs.getBigDecimal("NUCOT").toBigInteger();
            String cnpjHosp = rs.getString("CNPJHOSP");
            Float vlrnota = rs.getFloat("VLRNOTA");

            Date hhVenc;
            try {
                hhVenc = sdf.parse(rs.getString("DHVENC"));
            } catch (ParseException e) {
                hhVenc = new Date();
            }

            String contatoParc = rs.getString("CONTATOPARC");
            String endEntrega = rs.getString("ENDENTREGA");
            Integer codTPV = rs.getInt("CODTPV");
            String frete = rs.getString("FRETE");
            String email = rs.getString("EMAIL");
            String ramal = rs.getString("AD_RAMAL");

            String obs = "Email vendedora: " + DevUtil.nvl(email) +
                         " - Telefone: 31-3688-1900 ramal: " + DevUtil.nvl(ramal);

            ArrayList<BioIte> itens = new ArrayList<BioIte>();

            st2 = conn.prepareStatement(
                    "SELECT DISTINCT " +
                    "    BIOITE.SEQUENCIA, " +
                    "    BIOITE.CODPRODBIO, " +
                    "    BIOITE.CODPRODPARC, " +
                    "    CONVERT(NUMERIC(12,4), (ITE.VLRUNIT + (ITE.VLRIPI / ITE.QTDNEG))) AS VLRUNIT, " +
                    "    PRO.FABRICANTE, " +
                    "    ITE.QTDNEG, " +
                    "    CONVERT(NUMERIC(12,4), ITE.VLRUNIT) AS VLRLIQ, " +
                    "    PRO.NCM, " +
                    "    CONVERT(NUMERIC(10,2), ISNULL(ALIQICMS, 0) / 100) AS VLRICMS, " +
                    "    CONVERT(NUMERIC(10,2), ISNULL(ALIQIPI, 0) / 100) AS VLRIPI, " +
                    "    ITE.CODPROD, " +
                    "    PRO.REFERENCIA, " +
                    "    CASE WHEN ISNULL(ITE.VLRIPI, 0) = 0 THEN 'C1' ELSE 'C3' END AS IVA " +
                    "FROM TGFITE ITE " +
                    "INNER JOIN TGFCAB CAB ON ITE.NUNOTA = CAB.NUNOTA " +
                    "INNER JOIN TGFPRO PRO ON PRO.CODPROD = ITE.CODPROD " +
                    "INNER JOIN AD_COTBIOCAB BIOCAB ON BIOCAB.NUCOT = CAB.AD_CODCOTACAOBIONEXO " +
                    "INNER JOIN AD_PARBIONEXO PAR ON PAR.CNPJ = BIOCAB.CNPJHOSP " +
                    "INNER JOIN AD_COTBIOITE BIOITE " +
                    "    ON BIOITE.CODPROD = ITE.CODPROD " +
                    "   AND BIOITE.NUCOT = CAB.AD_CODCOTACAOBIONEXO " +
                    "   AND ITE.QTDNEG = BIOITE.QTDNEG " +
                    "WHERE CAB.NUNOTA = ?");

            st2.setInt(1, nunota.intValue());
            rs2 = st2.executeQuery();

            while (rs2.next()) {
                Integer sequencia = rs2.getInt("SEQUENCIA");
                BigInteger codprodBio = rs2.getBigDecimal("CODPRODBIO").toBigInteger();
                String codprodParc = rs2.getString("CODPRODPARC");
                Float vlrUnit = rs2.getFloat("VLRUNIT");
                String fabricante = rs2.getString("FABRICANTE");
                Integer qtdNeg = rs2.getInt("QTDNEG");
                Float vlrLiq = rs2.getFloat("VLRLIQ");
                String ncm = rs2.getString("NCM");
                Float vlrIcms = rs2.getFloat("VLRICMS");
                Float vlrIpi = rs2.getFloat("VLRIPI");
                Integer codProd = rs2.getInt("CODPROD");
                String referencia = rs2.getString("REFERENCIA");
                String iva = rs2.getString("IVA");

                itens.add(new BioIte(
                        nucot,
                        sequencia,
                        codprodBio,
                        codprodParc,
                        vlrUnit,
                        fabricante,
                        qtdNeg,
                        vlrLiq,
                        ncm,
                        vlrIcms,
                        vlrIpi,
                        codProd,
                        referencia,
                        iva
                ));
            }

            BioCab cab = new BioCab(
                    nucot,
                    "BRL",
                    vlrnota,
                    hhVenc,
                    endEntrega,
                    frete,
                    codTPV,
                    " ",
                    "0",
                    obs,
                    itens
            );

            cab.setCnpjHosp(cnpjHosp);
            cab.setContatoParc(contatoParc);

            return cab;
        } catch (Exception e) {
            DevUtil.log("Erro em getNota: " + e.getMessage());
            e.printStackTrace();
            return null;
        } finally {
            close(rs2, st2);
            close(rs, st);
        }
    }

    private static void close(ResultSet rs, PreparedStatement pst) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                DevUtil.log("Erro ao fechar ResultSet: " + e.getMessage());
            }
        }

        if (pst != null) {
            try {
                pst.close();
            } catch (SQLException e) {
                DevUtil.log("Erro ao fechar PreparedStatement: " + e.getMessage());
            }
        }
    }
}