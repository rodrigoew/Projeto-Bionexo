package br.com.sankhya.testes;

import java.math.BigInteger;
import java.sql.Connection;

import org.w3c.dom.Document;

import br.com.sankhya.DB;
import br.com.sankhya.DevUtil;
import br.com.sankhya.NotaDB;
import br.com.sankhya.geraXML;
import br.com.sankhya.entitites.BioCab;

public class MainApp {

    public static void main(String[] args) throws Exception {
        Integer retornoCodigo = Integer.valueOf(-1);
        BioCab nota = null;
        String respostaId = null;

        String login = "ws_hts_mg";
        String senha = "Qt#CHlGek1Gp";
        String operation = "WHU";
        String xmlEnvio = "";

        DevUtil.log("Início MainApp");

        Connection conn = DB.getConnection();
        BigInteger nunota = new BigInteger("601502");

        if (conn == null) {
            DevUtil.log("Conexão nula.");
            return;
        }

        if (!NotaDB.verificaLib(conn, nunota).booleanValue()) {
            DevUtil.log("Cotação não liberada.");
            return;
        }

        nota = NotaDB.getNota(conn, nunota);

        if (nota == null) {
            DevUtil.log("Nota não encontrada.");
            return;
        }

        xmlEnvio = geraXML.gerador(nota, login, senha, operation);

        if (xmlEnvio == null || xmlEnvio.trim().isEmpty()) {
            DevUtil.log("Falha ao gerar XML.");
            return;
        }

        DevUtil.log("XML gerado:");
        DevUtil.log(xmlEnvio);

        StringBuilder resposta = geraXML.enviaXML(xmlEnvio);

        if (resposta == null || resposta.toString().trim().isEmpty()) {
            DevUtil.log("Resposta vazia.");
            return;
        }

        DevUtil.log("Resposta recebida:");
        DevUtil.log(resposta.toString());

        Document doc = geraXML.convertStringToXMLDocument(resposta.toString());

        if (doc.getElementsByTagName("return") == null || doc.getElementsByTagName("return").getLength() == 0) {
            DevUtil.log("Tag <return> não encontrada.");
            return;
        }

        String[] partes = doc.getElementsByTagName("return").item(0).getTextContent().split(";");

        try {
            retornoCodigo = Integer.valueOf(Integer.parseInt(partes[0]));
        } catch (Exception e) {
            DevUtil.log("Erro ao interpretar retorno: " + e.getMessage());
        }

        if (retornoCodigo.intValue() == 1 && partes.length >= 3) {
            respostaId = partes[2];
            DevUtil.log("Resposta ID: " + respostaId);
        }

        DevUtil.log("Fim MainApp");
    }
}