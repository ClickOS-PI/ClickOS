package Persistence;

import BancoDeDados.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import Model.Equipamento;

public class EquipamentoDAO implements IEquipamentoCRUD {

    private static final String COLUNAS = "codigoDoEquipamento, tipo, marca, modelo, numeroDeSerie";

    @Override
    public void incluir(Equipamento objEquipamento) throws Exception {
        String sql = "INSERT INTO Equipamento("
                + "tipo, "
                + "marca, "
                + "modelo, "
                + "numeroDeSerie) "
                + "VALUES (?, ?, ?, ?) "
                + "RETURNING codigoDoEquipamento";

        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, objEquipamento.getTipo());
            ps.setString(2, objEquipamento.getMarca());
            ps.setString(3, objEquipamento.getModelo());
            serieParaBanco(ps, 4, objEquipamento.getNumeroDeSerie());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    objEquipamento.setCodigoDoEquipamento(rs.getInt(1));
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao gravar o equipamento: " + erro.getMessage());
        }
    }

    @Override
    public void alterar(Equipamento objEquipamento) throws Exception {
        String sql = "UPDATE Equipamento "
                + "SET tipo = ?, marca = ?, modelo = ?, numeroDeSerie = ? "
                + "WHERE codigoDoEquipamento = ?";

        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, objEquipamento.getTipo());
            ps.setString(2, objEquipamento.getMarca());
            ps.setString(3, objEquipamento.getModelo());
            serieParaBanco(ps, 4, objEquipamento.getNumeroDeSerie());
            ps.setInt(5, objEquipamento.getCodigoDoEquipamento());

            if (ps.executeUpdate() == 0) {
                throw new Exception("Equipamento não existe no banco");
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao atualizar o equipamento: " + erro.getMessage());
        }
    }

    @Override
    public Equipamento consultar(int codigo) throws Exception {
        List<Equipamento> achados = selecionar("SELECT " + COLUNAS + " FROM equipamento WHERE codigoDoEquipamento = ?", codigo);

        if (achados.isEmpty()) {
            throw new Exception("Equipamento não existe no banco");
        }

        return achados.get(0);
    }

    @Override
    public Equipamento consultarPorSerie(String numeroDeSerie) throws Exception {
        List<Equipamento> achados = selecionar("SELECT " + COLUNAS + " FROM equipamento WHERE numeroDeSerie = ?", numeroDeSerie);

        if (achados.isEmpty()) {
            return null;
        }

        return achados.get(0);
    }

    @Override
    public List<Equipamento> listagemDeEquipamentos() throws Exception {
        return selecionar("SELECT " + COLUNAS + " FROM equipamento ORDER BY tipo, marca, modelo");
    }

    private void serieParaBanco(PreparedStatement ps, int posicao, String serie) throws SQLException {
        if (serie.isEmpty()) {
            ps.setNull(posicao, Types.VARCHAR);
        } else {
            ps.setString(posicao, serie);
        }
    }

    private List<Equipamento> selecionar(String sql, Object... params) throws Exception {
        List<Equipamento> lista = new ArrayList<>();

        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String serie = rs.getString("numeroDeSerie");

                    if (serie == null) {
                        serie = "";
                    }

                    Equipamento equipamento = new Equipamento(
                            rs.getString("tipo"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            serie
                    );
                    equipamento.setCodigoDoEquipamento(rs.getInt("codigoDoEquipamento"));

                    lista.add(equipamento);
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao consultar equipamentos: " + erro.getMessage());
        }

        return lista;
    }
}
