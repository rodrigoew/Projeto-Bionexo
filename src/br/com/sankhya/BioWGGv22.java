package br.com.sankhya;

import java.math.BigDecimal;

import br.com.sankhya.extensions.actionbutton.AcaoRotinaJava;
import br.com.sankhya.extensions.actionbutton.ContextoAcao;

public class BioWGGv22 implements AcaoRotinaJava {

    @Override
    public void doAction(ContextoAcao ctx) throws Exception {
        BigDecimal codUsuLogado = ctx.getUsuarioLogado();

        String login = "ws_hts_mg";
        String senha = "Qt#CHlGek1Gp";
        String parametros = "LAYOUT=GG;ISO=0;VERSION=22;";

        DevUtil.log("Início da rotina BioWGGv22. Usuário: " + codUsuLogado);

        String resposta = geraXML.ObtemXMLResp(login, senha, parametros);

        if (resposta == null || resposta.trim().isEmpty()) {
            ctx.mostraErro("A Bionexo retornou resposta vazia.");
            return;
        }

        DevUtil.log("Resposta BioWGGv22:");
        DevUtil.log(resposta);

        ctx.setMensagemRetorno("Consulta GG v22 executada com sucesso.");
    }
}