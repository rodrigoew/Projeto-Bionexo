package br.com.sankhya;

import java.math.BigDecimal;

import br.com.sankhya.extensions.actionbutton.AcaoRotinaJava;
import br.com.sankhya.extensions.actionbutton.ContextoAcao;

public class BioWJG implements AcaoRotinaJava {

    @Override
    public void doAction(ContextoAcao ctx) throws Exception {
        BigDecimal codUsuLogado = ctx.getUsuarioLogado();

        String login = "ws_hts_mg";
        String senha = "Qt#CHlGek1Gp";
        String parametros = "LAYOUT=JG;ISO=0;";

        DevUtil.log("Início da rotina BioWJG. Usuário: " + codUsuLogado);

        String resposta = geraXML.ObtemXMLResp(login, senha, parametros);

        if (resposta == null || resposta.trim().isEmpty()) {
            ctx.mostraErro("A Bionexo retornou resposta vazia.");
            return;
        }

        DevUtil.log("Resposta BioWJG:");
        DevUtil.log(resposta);

        ctx.setMensagemRetorno("Consulta JG executada com sucesso.");
    }
}