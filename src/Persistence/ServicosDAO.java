package Persistence;

import BancoDeDados.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Model.Servicos;

public class ServicosDAO implements IServicosCRUD {
    
    private static final String COLUNAS = "codigoDoServico, descricaoDoServico, valorServico";
            
    @Override
    public void incluir(Servicos objServico) throws Exception {
        String sql = "INSERT INTO Servicos("
                   + "descricaoDoServico, "
                   + "valorServico) "
                   + "VALUES (?, ?) "
                   + "RETURNING codigoDoServico";
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            ps.setString(1, objServico.getDescricaoDoServico());
            ps.setDouble(2, objServico.getValorServico());
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    objServico.setCodigoDoServico(rs.getInt(1));
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao gravar o serviço: " + erro.getMessage());
        }
    }
    
    @Override
    public void alterar(Servicos objServico) throws Exception {
        String sql = "UPDATE Servicos "
                   + "SET descricaoDoServico = ?, valorServico = ? "
                   + "WHERE codigoDoServico = ?";
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            ps.setString(1, objServico.getDescricaoDoServico());
            ps.setDouble(2, objServico.getValorServico());
            ps.setInt(3, objServico.getCodigoDoServico());
            
            if (ps.executeUpdate() == 0) {
                throw new Exception("Servico não existe no banco.");
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao atualizar o serviço: " + erro.getMessage());
        }
    }
    
    @Override
    public Servicos consultar(int codigo) throws Exception {
        List<Servicos> achados = selecionar("SELECT " + COLUNAS + " FROM Servicos "
                                           + "WHERE codigoDoServico = ?", codigo);
        
        if (achados.isEmpty()) {
            throw new Exception("Serviço não existe no banco.");
        }
        
        return achados.get(0);
    }
    
    @Override
    public List<Servicos> buscar(String descricao) throws Exception {
        return selecionar("SELECT " + COLUNAS + " FROM Servicos "
                         + "WHERE descricaoDoServico ILIKE ? "
                         + "ORDER BY codigoDoServico", "%" + descricao.trim() + "%");
    }
    
    @Override
    public List<Servicos> listagemDeServicos() throws Exception {
        return selecionar("SELECT " + COLUNAS + " FROM Servicos "
                         + "ORDER BY codigoDoServico");
    }
    
    private List<Servicos> selecionar(String sql, Object... params) throws Exception {
        List<Servicos> lista = new ArrayList<>();
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Servicos servico = new Servicos(rs.getString("descricaoDoServico"), rs.getDouble("valorServico"));
                    servico.setCodigoDoServico(rs.getInt("codigoDoServico"));
                    
                    lista.add(servico);
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao consultar os serviços: " + erro.getMessage());
        }
        
        return lista;
    }
}
