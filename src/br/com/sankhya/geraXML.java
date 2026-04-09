package br.com.sankhya;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;

import br.com.sankhya.entitites.BioCab;
import br.com.sankhya.entitites.BioIte;

public class geraXML {

    private static final String ENDPOINT = "https://ws.bionexo.com.br/BionexoBean";

    private geraXML() {
    }

    public static String gerador(BioCab nota, String login, String senha, String operation) {
        if (nota == null) {
            return null;
        }

        StringBuilder itensXml = new StringBuilder();

        if (nota.getItens() != null) {
            for (BioIte ite : nota.getItens()) {
                itensXml.append("<Item_Pdc>");
                itensXml.append(tag("Sequencia", DevUtil.nvl(ite.getSequencia())));
                itensXml.append(tag("Id_Artigo", DevUtil.nvl(ite.getCodprodBio())));
                itensXml.append(tag("Codigo_Produto", DevUtil.nvl(ite.getCodprodParc())));
                itensXml.append(tag("Preco_Unitario", DevUtil.formatDecimal(ite.getVlrUnit())));
                itensXml.append(tag("Fabricante", DevUtil.nvl(ite.getFabricante())));
                itensXml.append(tag("Embalagem", "CAIXA"));
                itensXml.append(tag("Quantidade_Embalagem", DevUtil.nvl(ite.getQtdNeg())));
                itensXml.append(tag("Comentario", "-"));
                itensXml.append(tag("IVA", DevUtil.nvl(ite.getIva())));
                itensXml.append(tag("Preco_Unitario_Liquido", DevUtil.formatDecimal(ite.getVlrLiq())));
                itensXml.append(tag("NCM", DevUtil.nvl(ite.getNcm())));
                itensXml.append(tag("ICMS", DevUtil.formatDecimal(ite.getVlrIcms())));
                itensXml.append(tag("IPI", DevUtil.formatDecimal(ite.getVlrIpi())));
                itensXml.append(tag("Codigo_Rastreabilidade", DevUtil.nvl(ite.getReferencia())));
                itensXml.append(tag("Codigo_Fornecedor", DevUtil.nvl(ite.getCodProd())));
                itensXml.append("</Item_Pdc>");
            }
        }

        String validadeProposta = "";
        if (nota.getHhVenc() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            validadeProposta = sdf.format(nota.getHhVenc());
        }

        String xmlInterno =
                "<Resposta>" +
                    "<Cabecalho>" +
                        tag("Id_Pdc", DevUtil.nvl(nota.getNucot())) +
                        tag("CNPJ_Hospital", DevUtil.onlyNumbers(nota.getCnpjHosp())) +
                        tag("Faturamento_Minimo", DevUtil.formatDecimal(nota.getVlrnota())) +
                        tag("Prazo_Entrega", DevUtil.nvl(nota.getDiasEntrega())) +
                        tag("Validade_Proposta", validadeProposta) +
                        tag("Id_Forma_Pagamento", DevUtil.nvl(nota.getCodTPV())) +
                        tag("Frete", DevUtil.nvl(nota.getFrete())) +
                        tag("Observacoes", DevUtil.nvl(nota.getObs())) +
                    "</Cabecalho>" +
                    "<Itens_Pdc>" +
                        itensXml +
                    "</Itens_Pdc>" +
                "</Resposta>";

        String soap =
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:web=\"http://webservice.bionexo.com/\">" +
                    "<soapenv:Header/>" +
                    "<soapenv:Body>" +
                        "<web:post>" +
                            tag("login", login) +
                            tag("password", senha) +
                            tag("operation", operation) +
                            tag("parameters", "") +
                            "<xml><![CDATA[" + xmlInterno + "]]></xml>" +
                        "</web:post>" +
                    "</soapenv:Body>" +
                "</soapenv:Envelope>";

        return soap;
    }

    public static StringBuilder enviaXML(String xml) throws Exception {
        HttpURLConnection conn = null;

        try {
            URL url = new URL(ENDPOINT);
            conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setUseCaches(false);
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);

            conn.setRequestProperty("Accept-Charset", "UTF-8");
            conn.setRequestProperty("Content-Type", "text/xml; charset=UTF-8");
            conn.setRequestProperty("SOAPAction", "");

            byte[] payload = xml.getBytes(StandardCharsets.UTF_8);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload);
                os.flush();
            }

            int status = conn.getResponseCode();

            InputStream stream = (status >= 200 && status < 300)
                    ? conn.getInputStream()
                    : conn.getErrorStream();

            StringBuilder body = new StringBuilder();

            if (stream != null) {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        body.append(line).append('\n');
                    }
                }
            }

            DevUtil.log("HTTP STATUS: " + status);
            DevUtil.log("HTTP BODY: " + body);

            if (status >= 400) {
                throw new Exception("HTTP " + status + " retornado pela Bionexo. Corpo: " + body);
            }

            return body;

        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    public static Document convertStringToXMLDocument(String xmlString) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(false);
            DocumentBuilder builder = factory.newDocumentBuilder();
            return builder.parse(new ByteArrayInputStream(xmlString.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new RuntimeException("Erro ao converter String para XML Document", e);
        }
    }

    public static String ObtemXMLResp(String login, String senha, String parametros) throws Exception {
        String soap =
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:web=\"http://webservice.bionexo.com/\">" +
                    "<soapenv:Header/>" +
                    "<soapenv:Body>" +
                        "<web:get>" +
                            tag("login", login) +
                            tag("password", senha) +
                            tag("parameters", parametros) +
                        "</web:get>" +
                    "</soapenv:Body>" +
                "</soapenv:Envelope>";

        return enviaXML(soap).toString();
    }

    public static String ObtemXMLRespID(String login, String senha, BigInteger id, String operation) throws Exception {
        String parametros = "ID=" + id + ";";
        String soap =
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:web=\"http://webservice.bionexo.com/\">" +
                    "<soapenv:Header/>" +
                    "<soapenv:Body>" +
                        "<web:get>" +
                            tag("login", login) +
                            tag("password", senha) +
                            tag("operation", operation) +
                            tag("parameters", parametros) +
                        "</web:get>" +
                    "</soapenv:Body>" +
                "</soapenv:Envelope>";

        return enviaXML(soap).toString();
    }

    private static String tag(String nome, Object valor) {
        return "<" + nome + ">" + escapeXml(DevUtil.nvl(valor)) + "</" + nome + ">";
    }

    private static String escapeXml(String valor) {
        if (valor == null) {
            return "";
        }
        return valor
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}