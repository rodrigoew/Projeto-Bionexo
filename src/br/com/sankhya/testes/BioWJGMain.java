package br.com.sankhya.testes;

import br.com.sankhya.DevUtil;
import br.com.sankhya.geraXML;

public class BioWJGMain {

    public static void main(String[] args) throws Exception {
        String login = "ws_hts_mg";
        String senha = "Qt#CHlGek1Gp";
        String parametros = "LAYOUT=JG;ISO=0;";

        DevUtil.log("Início BioWJGMain");

        String resposta = geraXML.ObtemXMLResp(login, senha, parametros);

        DevUtil.log("Resposta:");
        DevUtil.log(resposta);
    }
}