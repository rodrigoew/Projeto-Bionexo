package br.com.sankhya.testes;

import java.sql.Connection;

import br.com.sankhya.DB;
import br.com.sankhya.DevUtil;

public class MainAppTestes {

    public static void main(String[] args) {
        try {
            Connection conn = DB.getConnection();

            if (conn != null && !conn.isClosed()) {
                DevUtil.log("Conexão com banco realizada com sucesso.");
            } else {
                DevUtil.log("Falha ao conectar no banco.");
            }

            DB.CloseConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}