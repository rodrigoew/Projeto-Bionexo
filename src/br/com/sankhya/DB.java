package br.com.sankhya;

import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {

    private static Connection connection;

    // Objetos usados quando a conexão vier do Sankhya via reflection
    private static Object japeSessionHandle;
    private static Object jdbcWrapper;

    private static final String AMBIENTE = "PRODUCAO"; // TESTE ou PRODUCAO

    private static final String URL_TESTE =
            "jdbc:sqlserver://192.168.0.15:1433;DatabaseName=SANKHYA_TREINA;encrypt=true;trustServerCertificate=true;";
    private static final String URL_PRODUCAO =
            "jdbc:sqlserver://192.168.0.5:1433;DatabaseName=SANKHYA_PROD;encrypt=true;trustServerCertificate=true;";

    private static final String USER = "sankhya";
    private static final String PASSWORD = "gap951753";

    private DB() {
    }

    public static Connection getConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                return connection;
            }
        } catch (SQLException e) {
            DevUtil.log("Conexão existente inválida: " + e.getMessage());
        }

        // 1) Tenta obter conexão pelo próprio Sankhya (sem imports fixos)
        connection = tryGetConnectionFromSankhya();

        if (connection != null) {
            DevUtil.log("Conexão obtida via contexto do Sankhya.");
            return connection;
        }

        // 2) Fallback para JDBC direto
        connection = tryGetConnectionByJdbc();

        if (connection != null) {
            DevUtil.log("Conexão obtida via JDBC direto.");
        } else {
            DevUtil.log("Falha ao obter conexão com o banco por todos os meios.");
        }

        return connection;
    }

    public static void CloseConnection() {
        // Se veio do JDBC direto
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                    DevUtil.log("Conexão JDBC encerrada com sucesso.");
                }
            } catch (SQLException e) {
                DevUtil.log("Erro ao fechar conexão JDBC: " + e.getMessage());
            } finally {
                connection = null;
            }
        }

        // Se veio do Sankhya via reflection
        try {
            if (jdbcWrapper != null) {
                Class<?> jdbcWrapperClass = Class.forName("br.com.sankhya.jape.dao.JdbcWrapper");
                Method closeSessionMethod = jdbcWrapperClass.getMethod("closeSession", jdbcWrapperClass);
                closeSessionMethod.invoke(null, jdbcWrapper);
                jdbcWrapper = null;
                DevUtil.log("JdbcWrapper encerrado com sucesso.");
            }
        } catch (ClassNotFoundException e) {
            // ambiente sem classes do Sankhya no classpath local
        } catch (Exception e) {
            DevUtil.log("Erro ao fechar JdbcWrapper: " + e.getMessage());
        }

        try {
            if (japeSessionHandle != null) {
                Class<?> japeSessionClass = Class.forName("br.com.sankhya.jape.core.JapeSession");
                Class<?> sessionHandleClass = Class.forName("br.com.sankhya.jape.core.JapeSession$SessionHandle");
                Method closeMethod = japeSessionClass.getMethod("close", sessionHandleClass);
                closeMethod.invoke(null, japeSessionHandle);
                japeSessionHandle = null;
                DevUtil.log("JapeSession encerrada com sucesso.");
            }
        } catch (ClassNotFoundException e) {
            // ambiente sem classes do Sankhya no classpath local
        } catch (Exception e) {
            DevUtil.log("Erro ao fechar JapeSession: " + e.getMessage());
        }
    }

    private static Connection tryGetConnectionFromSankhya() {
        try {
            Class<?> japeSessionClass = Class.forName("br.com.sankhya.jape.core.JapeSession");
            Method openMethod = japeSessionClass.getMethod("open");
            japeSessionHandle = openMethod.invoke(null);

            Class<?> entityFacadeFactoryClass = Class.forName("br.com.sankhya.modelcore.util.EntityFacadeFactory");
            Method getDWFFacadeMethod = entityFacadeFactoryClass.getMethod("getDWFFacade");
            Object entityFacade = getDWFFacadeMethod.invoke(null);

            Method getJdbcWrapperMethod = entityFacade.getClass().getMethod("getJdbcWrapper");
            jdbcWrapper = getJdbcWrapperMethod.invoke(entityFacade);

            Method openSessionMethod = jdbcWrapper.getClass().getMethod("openSession");
            openSessionMethod.invoke(jdbcWrapper);

            Method getConnectionMethod = jdbcWrapper.getClass().getMethod("getConnection");
            Object connObj = getConnectionMethod.invoke(jdbcWrapper);

            if (connObj instanceof Connection) {
                return (Connection) connObj;
            }

            return null;
        } catch (ClassNotFoundException e) {
            DevUtil.log("Classes do Sankhya/Jape não encontradas no ambiente atual.");
            return null;
        } catch (Exception e) {
            DevUtil.log("Falha ao obter conexão via Sankhya: " + e.getMessage());
            return null;
        }
    }

    private static Connection tryGetConnectionByJdbc() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            String url = getUrlByAmbiente();
            return DriverManager.getConnection(url, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            DevUtil.log("Driver SQL Server não encontrado: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            DevUtil.log("Erro ao obter conexão via JDBC: " + e.getMessage());
            return null;
        }
    }

    private static String getUrlByAmbiente() {
        if ("PRODUCAO".equalsIgnoreCase(AMBIENTE)) {
            return URL_PRODUCAO;
        }
        return URL_TESTE;
    }
}