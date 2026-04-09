package br.com.sankhya;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DevUtil {

    private static final DecimalFormat DF_2 = new DecimalFormat("0.00");
    private static final SimpleDateFormat SDF = new SimpleDateFormat("dd/MM/yyyy");

    private DevUtil() {
    }

    public static String nvl(String valor) {
        return valor == null ? "" : valor;
    }

    public static String nvl(Object valor) {
        return valor == null ? "" : valor.toString();
    }

    public static String formatDecimal(Float valor) {
        if (valor == null) {
            return "0.00";
        }
        return DF_2.format(valor).replace(",", ".");
    }

    public static String formatDecimal(Double valor) {
        if (valor == null) {
            return "0.00";
        }
        return DF_2.format(valor).replace(",", ".");
    }

    public static String formatDate(Date data) {
        if (data == null) {
            return "";
        }
        return SDF.format(data);
    }

    public static Integer toInt(Object valor) {
        try {
            if (valor == null) return 0;
            return Integer.parseInt(valor.toString());
        } catch (Exception e) {
            return 0;
        }
    }

    public static Float toFloat(Object valor) {
        try {
            if (valor == null) return 0f;
            return Float.parseFloat(valor.toString());
        } catch (Exception e) {
            return 0f;
        }
    }

    public static String onlyNumbers(String valor) {
        if (valor == null) return "";
        return valor.replaceAll("[^0-9]", "");
    }

    public static void log(String mensagem) {
        System.out.println("[DevUtil] " + mensagem);
    }
}