package br.com.sankhya.testes;

import br.com.sankhya.DevUtil;
import br.com.sankhya.geraXML;

public class BioWGAMain {

    public static void main(String[] args) throws Exception {
        String login = "ws_hts_mg";
        String senha = "Qt#CHlGek1Gp";
        String parametros = "LAYOUT=WG;ISO=0;VERSION=22;";

        DevUtil.log("Início BioWGAMain");

        String resposta = geraXML.ObtemXMLResp(login, senha, parametros);

        DevUtil.log("Resposta:");
        DevUtil.log(resposta);
    }
}