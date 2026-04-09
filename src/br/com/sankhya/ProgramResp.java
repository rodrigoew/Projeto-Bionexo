package br.com.sankhya;

import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;

public class ProgramResp {

    public ProgramResp() {
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Inicio");

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        GregorianCalendar gc = new GregorianCalendar();

        String dataAtual = sdf.format(gc.getTime());

        String url = "https://ws.bionexo.com.br/BionexoBean";
        String login = "ws_hts_mg";
        String senha = "Qt#CHlGek1Gp";
        String charset = "UTF-8";

        String parametros = "LAYOUT=WG;ISO=0;DT_BEGIN=04/03/2022 00:00:00;DT_END=04/03/2022 23:59:00;";

        String resposta = geraXML.ObtemXMLResp(login, senha, parametros);

        System.out.println(resposta);
    }
}