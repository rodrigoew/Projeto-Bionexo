package br.com.sankhya;

import java.math.BigDecimal;

import br.com.sankhya.extensions.actionbutton.AcaoRotinaJava;
import br.com.sankhya.extensions.actionbutton.ContextoAcao;

public class BioWGAv22 implements AcaoRotinaJava {

    @Override
    public void doAction(ContextoAcao ctx) throws Exception {
        BigDecimal codUsuLogado = ctx.getUsuarioLogado();

        String login = "ws_hts_mg";
        String senha = "Qt#CHlGek1Gp";
        String parametros = "LAYOUT=WG;ISO=0;VERSION=22;";

        DevUtil.log("Início da rotina BioWGAv22. Usuário: " + codUsuLogado);

        String resposta = geraXML.ObtemXMLResp(login, senha, parametros);

        if (resposta == null || resposta.trim().isEmpty()) {
            ctx.mostraErro("A Bionexo retornou resposta vazia.");
            return;
        }

        DevUtil.log("Resposta BioWGAv22:");
        DevUtil.log(resposta);

        ctx.setMensagemRetorno("Consulta WG v22 executada com sucesso.");
    }
}