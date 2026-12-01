package Persistence;

import BancoDeDados.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Model.Tecnico;

public class TecnicoDAO implements ITecnicoCRUD {
    
    private static final String COLUNAS = "codigoDoTecnico, nomeCompleto, cargo";
    
    @Override
    public void incluir(Tecnico objTecnico) throws Exception {
        String sql = "INSERT INTO Tecnico("
                   + "nomeCompleto, "
                   + "cargo) "
                   + "VALUES (?, ?) "
                   + "RETURNING codigoDoTecnico";
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            ps.setString(1, objTecnico.getNomeCompleto());
            ps.setString(2, objTecnico.getCargo());
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    objTecnico.setCodigoDoTecnico(1);
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao gravar o técnico " + erro.getMessage());
        }
    }
    
    @Override
    public void alterar(Tecnico objTecnico) throws Exception {
            String slq = "UPDATE Tecnico "
                       + "SET nomeCompleto = ?, cargo = ? "
                       + "WHERE codigoDoTecnico = ?";
            
            try (Connection conexao = ConexaoBD.getConexao();
                 PreparedStatement ps = conexao.prepareStatement(slq)) {
                
                ps.setString(1, objTecnico.getNomeCompleto());
                ps.setString(2, objTecnico.getCargo());
                ps.setInt(3, objTecnico.getCodigoDoTecnico());
                
                if (ps.executeUpdate() == 0) {
                    throw new Exception("Técnico não existe no banco.");
                }
            } catch (SQLException erro) {
                throw new Exception("Erro ao atualizar o técnico: " + erro.getMessage());
            }
    }
    
    @Override
    public Tecnico consultar(int codigo) throws Exception {
        List<Tecnico> achados = selecionar("SELECT " + COLUNAS + " FROM Tecnico "
                                          + "WHERE codigoDoTecnico = ?", codigo);
        
        if (achados.isEmpty()) {
            throw new Exception("Técnico não existe no banco.");
        }
        
        return achados.get(0);
    }
    
    @Override
    public List<Tecnico> buscar(String nome) throws Exception {
        return selecionar("SELECT " + COLUNAS + " FROM Tecnico "
                         + "WHERE nomeCompleto ILIKE ? "
                         + "ORDER BY nomeCompleto", "%" + nome.trim() + "%");
    }
    
    @Override
    public List<Tecnico> listagemDeTecnicos() throws Exception {
        return selecionar("SELECT " + COLUNAS + " FROM Tecnico "
                         + "ORDER BY nomeCompleto");
    }
    
    private List<Tecnico> selecionar(String sql, Object... params) throws Exception {
        List<Tecnico> lista = new ArrayList<>();
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Tecnico tecnico = new Tecnico(rs.getString("nomeCompleto"), rs.getString("cargo"));
                    tecnico.setCodigoDoTecnico(rs.getInt("codigoDoTecnico"));
                    
                    lista.add(tecnico);
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao consultar os técnicos: " + erro.getMessage());
        }
        
        return lista;
    }
}
