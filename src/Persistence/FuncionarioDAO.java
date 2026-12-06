package Persistence;

import BancoDeDados.ConexaoBD;
import Model.Funcionario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FuncionarioDAO {

    private static final String COLUNAS = "id, nome, cpf, login, senha, primeiroAcesso";

    public Funcionario autenticar(String login, String senha) throws Exception {
        String sql = "SELECT " + COLUNAS + " FROM Funcionario "
                + "WHERE login = ? AND senha = ?";

        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, login);
            ps.setString(2, senha);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Funcionario(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("login"),
                            rs.getString("senha"),
                            rs.getBoolean("primeiroAcesso")
                    );
                }
            } catch (SQLException erro) {
                throw new Exception("Erro ao autenticar funcionário: " + erro.getMessage());
            }

            return null;
        }
    }

    public Funcionario buscarPorLogin(String login) throws Exception {
        String sql = "SELECT " + COLUNAS + " FROM Funcionario "
                + "WHERE login = ?";

        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, login);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Funcionario(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("login"),
                            rs.getString("senha"),
                            rs.getBoolean("primeiroAcesso")
                    );
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao consultar funcionário: " + erro.getMessage());
        }

        return null;
    }

    public Funcionario buscarPorCpf(String cpfSomenteDigitos) throws Exception {
        String sql = "SELECT " + COLUNAS + " FROM Funcionario "
                + "WHERE REGEXP_REPLACE(cpf, '[^0-9]', '', 'g') = ?";

        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, cpfSomenteDigitos);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Funcionario(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("login"),
                            rs.getString("senha"),
                            rs.getBoolean("primeiroAcesso")
                    );
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao consultar funcionário pelo CPF: " + erro.getMessage());
        }

        return null;
    }

    public void atualizarSenha(int id, String novaSenha) throws Exception {
        String sql = "UPDATE Funcionario "
                + "SET senha = ?, primeiroAcesso = FALSE "
                + "WHERE id = ?";

        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, novaSenha);
            ps.setInt(2, id);

            if (ps.executeUpdate() == 0) {
                throw new Exception("Funcionário não encontrado no banco.");
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao atualizar a senha: " + erro.getMessage());
        }
    }
}
