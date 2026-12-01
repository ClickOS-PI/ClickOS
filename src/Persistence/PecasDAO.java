package Persistence;

import BancoDeDados.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Model.Pecas;

public class PecasDAO implements IPecasCRUD {
    
    private static final String COLUNAS = "codigoDaPeca, nomeDaPeca, descricaoDaPeca, valorUnitario";
    
    @Override
    public void incluir(Pecas objPeca) throws Exception {
        String sql = "INSERT INTO Pecas("
                   + "nomeDaPeca, "
                   + "descricaoDaPeca, "
                   + "valorUnitario) "
                   + "VALUES (?, ?, ?) "
                   + "RETURNING codigoDaPeca";
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            ps.setString(1, objPeca.getNomeDaPeca());
            ps.setString(2, objPeca.getNomeDaPeca());
            ps.setString(3, objPeca.getNomeDaPeca());
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    objPeca.setCodigoDaPeca(rs.getInt(1));
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao gravar a peça: " + erro.getMessage());
        }
    }
    
    @Override
    public void alterar(Pecas objPeca) throws Exception {
        String sql = "UPDATE Pecas "
                   + "SET nomeDaPeca = ?, descricaoDaPeca = ?, valorUnitario = ? "
                   + "WHERE codigoDaPeca = ?";
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            ps.setString(1, objPeca.getNomeDaPeca());
            ps.setString(2, objPeca.getNomeDaPeca());
            ps.setString(3, objPeca.getNomeDaPeca());
            ps.setInt(4, objPeca.getCodigoDaPeca());
            
            if (ps.executeUpdate() == 0) {
                throw new Exception("Peça não existe no banco.");
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao atualizar a peça " + erro.getMessage());
        }
    }
    
    @Override
    public Pecas consultar(int codigo) throws Exception {
        List<Pecas> achadas = selecionar("SELECT " + COLUNAS + " FROM Pecas "
                                        + "WHERE codigoDaPeca = ?", codigo);
        
        if (achadas.isEmpty()) {
            throw new Exception("Peça não existe no banco.");
        }
        
        return achadas.get(0);
    }
    
    @Override
    public List<Pecas> buscar(String nome) throws Exception {
        return selecionar("SELECT " + COLUNAS + " FROM Pecas "
                         + "WHERE nomeDaPeca ILIKE ? "
                         + "ORDER BY codigoDaPeca", "%" + nome.trim() + "%");
    }
    
    @Override
    public List<Pecas> listagemDePecas() throws Exception {
        return selecionar("SELECT " + COLUNAS + " FROM Pecas "
                         + "ORDER BY codigoDaPeca");
    }
    
    private List<Pecas> selecionar(String sql, Object... params) throws Exception {
        List<Pecas> lista = new ArrayList<>();
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pecas peca = new Pecas(rs.getString("nomeDaPeca"), rs.getString("descricaoDaPeca"), rs.getDouble("ValorUnitario"));
                    peca.setCodigoDaPeca(rs.getInt("codigoDaPeca")); 
                    lista.add(peca);
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao consultar peças: " + erro.getMessage());
        }
        
        return lista;
    }
}
