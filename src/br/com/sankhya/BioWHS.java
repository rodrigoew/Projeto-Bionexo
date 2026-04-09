package br.com.sankhya;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Connection;

import org.w3c.dom.Document;

import br.com.sankhya.entitites.BioCab;
import br.com.sankhya.extensions.actionbutton.AcaoRotinaJava;
import br.com.sankhya.extensions.actionbutton.ContextoAcao;
import br.com.sankhya.extensions.actionbutton.Registro;

public class BioWHS implements AcaoRotinaJava {

    @Override
    public void doAction(ContextoAcao ctx) throws Exception {
        BigDecimal codUsuLogado = ctx.getUsuarioLogado();
        Integer retornoCodigo = Integer.valueOf(-1);
        BioCab nota = null;
        String respostaId = null;

        String login = "ws_hts_mg";
        String senha = "Qt#CHlGek1Gp";
        String operation = "WHS";
        String xmlEnvio = "";

        Registro[] linhas = ctx.getLinhas();

        if (linhas == null || linhas.length == 0) {
            ctx.mostraErro("Nenhuma cotação foi selecionada.");
            return;
        }

        if (linhas.length > 1) {
            ctx.mostraErro("Selecione apenas uma cotação. Quantidade selecionada: " + linhas.length);
            return;
        }

        Integer diasEntrega = 0;
        String obs = "";

        try {
            Object diasEntregaObj = ctx.getParam("DIASENTREGA");
            if (diasEntregaObj != null) {
                diasEntrega = Integer.parseInt(diasEntregaObj.toString());
            }
        } catch (Exception e) {
            DevUtil.log("Não foi possível obter DIASENTREGA: " + e.getMessage());
        }

        try {
            Object obsObj = ctx.getParam("OBS");
            if (obsObj != null) {
                obs = obsObj.toString();
            }
        } catch (Exception e) {
            DevUtil.log("Não foi possível obter OBS: " + e.getMessage());
        }

        Connection conn = DB.getConnection();
        if (conn == null) {
            ctx.mostraErro("Não foi possível obter conexão com o banco.");
            return;
        }

        try {
            BigInteger nunota = new BigInteger(linhas[0].getCampo("NUNOTA").toString());

            if (!NotaDB.verificaLib(conn, nunota)) {
                ctx.mostraErro("Cotação não liberada. Apenas cotações em confnota podem ser respondidas.");
                return;
            }

            nota = NotaDB.getNota(conn, nunota);

            if (nota == null) {
                ctx.mostraErro("Pedido gerado pela Tela Cotação de Portais ou sem de-para do tipo de negociação. Responda pelo portal.");
                return;
            }

            nota.setDiasEntrega(String.valueOf(diasEntrega));
            nota.setObs(DevUtil.nvl(nota.getObs()) + " - " + DevUtil.nvl(obs));

            xmlEnvio = geraXML.gerador(nota, login, senha, operation);

            if (xmlEnvio == null || xmlEnvio.trim().isEmpty()) {
                ctx.mostraErro("Não foi possível gerar o XML de envio.");
                return;
            }

            DevUtil.log("XML gerado:");
            DevUtil.log(xmlEnvio);

            StringBuilder resposta;
            try {
                resposta = geraXML.enviaXML(xmlEnvio);
            } catch (Exception e) {
                String msg = e.getMessage();
                if (msg == null || msg.trim().isEmpty()) {
                    msg = "Falha ao enviar XML para a Bionexo.";
                }
                ctx.mostraErro(msg);
                return;
            }

            if (resposta == null || resposta.toString().trim().isEmpty()) {
                ctx.mostraErro("A Bionexo retornou resposta vazia.");
                return;
            }

            DevUtil.log("Resposta recebida:");
            DevUtil.log(resposta.toString());

            Document doc = geraXML.convertStringToXMLDocument(resposta.toString());

            if (doc.getElementsByTagName("return") == null || doc.getElementsByTagName("return").getLength() == 0) {
                ctx.mostraErro("Não foi encontrada a tag <return> na resposta da Bionexo.");
                return;
            }

            String[] partes = doc.getElementsByTagName("return").item(0).getTextContent().split(";");

            try {
                retornoCodigo = Integer.valueOf(Integer.parseInt(partes[0]));
            } catch (Exception e) {
                DevUtil.log("Erro ao interpretar código de retorno: " + e.getMessage());
            }

            if (retornoCodigo.intValue() == -1) {
                ctx.setMensagemRetorno("Erro ao gerar cotação: " + partes[partes.length - 1]);
                return;
            }

            if (retornoCodigo.intValue() == 1 && partes.length >= 3) {
                respostaId = partes[2];

                NotaDB.salvaresp(
                        conn,
                        nota.getNucot(),
                        xmlEnvio,
                        resposta.toString(),
                        respostaId,
                        Integer.valueOf(codUsuLogado.intValue())
                );

                if (partes.length == 3) {
                    ctx.setMensagemRetorno("Cotação respondida com sucesso.");
                } else {
                    ctx.setMensagemRetorno("Cotação respondida com ressalvas: " + partes[partes.length - 1]);
                }
                return;
            }

            ctx.setMensagemRetorno("Retorno recebido, mas não foi possível interpretar a resposta da Bionexo.");
        } finally {
            DB.CloseConnection();
        }
    }
}