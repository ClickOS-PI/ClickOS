package BancoDeDados;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {
    private static final String DRIVER  = "org.postgresql.Driver";
    private static final String URL     = "jdbc:postgresql://localhost:5432/clickos";
    private static final String USUARIO = "postgres";
    private static final String SENHA   = "Dpem4731";
    
    private static Connection conexao = null;
    
    private ConexaoBD() {}
    
    public static Connection getConexao() throws Exception {
        try {
            if (conexao == null || conexao.isClosed()) {
                Class.forName(DRIVER);
                conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            }
        } catch (ClassNotFoundException erro) {
            throw new Exception("Erro no Drive do Banco: " + erro.getMessage());
        } catch (SQLException erro) {
            throw new Exception("Erro de Dados do Banco: " + erro.getMessage());
        }
        
        return conexao;
    }
}
