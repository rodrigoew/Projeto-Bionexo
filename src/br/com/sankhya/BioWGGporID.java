package br.com.sankhya;

import java.math.BigDecimal;
import java.math.BigInteger;

import br.com.sankhya.extensions.actionbutton.AcaoRotinaJava;
import br.com.sankhya.extensions.actionbutton.ContextoAcao;

public class BioWGGporID implements AcaoRotinaJava {

    @Override
    public void doAction(ContextoAcao ctx) throws Exception {
        BigDecimal codUsuLogado = ctx.getUsuarioLogado();

        String login = "ws_hts_mg";
        String senha = "Qt#CHlGek1Gp";
        String operation = "WGG";

        BigInteger id = BigInteger.ZERO;

        try {
            Object idObj = ctx.getParam("ID");
            if (idObj != null) {
                id = new BigInteger(idObj.toString());
            }
        } catch (Exception e) {
            DevUtil.log("Não foi possível obter o parâmetro ID: " + e.getMessage());
        }

        if (BigInteger.ZERO.equals(id)) {
            ctx.mostraErro("Informe um ID válido para consulta.");
            return;
        }

        DevUtil.log("Início da rotina BioWGGporID. Usuário: " + codUsuLogado + " / ID: " + id);

        String resposta = geraXML.ObtemXMLRespID(login, senha, id, operation);

        if (resposta == null || resposta.trim().isEmpty()) {
            ctx.mostraErro("A Bionexo retornou resposta vazia.");
            return;
        }

        DevUtil.log("Resposta BioWGGporID:");
        DevUtil.log(resposta);

        ctx.setMensagemRetorno("Consulta por ID executada com sucesso.");
    }
}