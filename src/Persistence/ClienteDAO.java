package Persistence;

import BancoDeDados.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Model.Cliente;
import Model.PessoaFisica;
import Model.PessoaJuridica;

public class ClienteDAO implements IClienteCRUD {
    
    private static final String COLUNAS = "codigoDoCliente, tipoCliente, cpf_cnpj, nome_RazaoSocial, nomeSocial, telefone_ddd, telefone_numero";
    
    @Override
    public void incluir(Cliente objCliente) throws Exception {
        String sql = "INSERT INTO Cliente("
                + "tipoCliente, "
                + "cpf_cnpj, "
                + "nome_razaoSocial, "
                + "nomeSocial, "
                + "telefone_ddd, "
                + "telefone_numero) "
                + "VALUES (?, ?, ?, ?, ?, ?) "
                + "RETURNING codigoDoCliente";
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            if (objCliente instanceof PessoaFisica) {
                PessoaFisica pf = (PessoaFisica) objCliente;
                
                ps.setString(1, "PF");
                ps.setString(2, pf.getCPF());
                ps.setString(3, pf.getNomeCompleto());
                ps.setString(4, pf.getNomeSocial());
            } else {
                PessoaJuridica pj = (PessoaJuridica) objCliente;
                
                ps.setString(1, "PJ");
                ps.setString(2, pj.getCNPJ());
                ps.setString(3, pj.getRazaoSocial());
                ps.setString(4, "");
            }
            
            ps.setString(5, objCliente.getTelefone_DDD());
            ps.setString(6, objCliente.getTelefone_Numero());
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    objCliente.setCodigoDoCliente(rs.getInt(1));
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao gravar o cliente: " + erro.getMessage());
        }
    }
    
    @Override
    public void alterar(Cliente objCliente) throws Exception {
        String sql = "UPDATE Cliente "
                   + "SET cpf_cnpj = ?, nome_razaoSocial = ?, nomeSocial = ?, telefone_ddd = ?, telefone_numero = ? "
                   + "WHERE codigoDoCliente = ?";
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            ps.setString(1, objCliente.getDocumento());
            
            if (objCliente instanceof PessoaFisica) {
                PessoaFisica pf = (PessoaFisica) objCliente;
                
                ps.setString(2, pf.getNomeCompleto());
                ps.setString(3, pf.getNomeSocial());
            } else {
                PessoaJuridica pj = (PessoaJuridica) objCliente;
                
                ps.setString(2, pj.getRazaoSocial());
                ps.setString(3, "");
            }
            
            ps.setString(4, objCliente.getTelefone_DDD());
            ps.setString(5, objCliente.getTelefone_Numero());
            ps.setInt(6, objCliente.getCodigoDoCliente());
            
            int linhasAfetadas = ps.executeUpdate();
            if (linhasAfetadas == 0) {
                throw new Exception("Cliente não existe no banco.");
            }
        }  catch (SQLException erro) {
            throw new Exception("Erro ao atualizar o cliente: " + erro.getMessage());
        }
    }
    
    @Override
    public Cliente consultar(int codigo) throws Exception {
        List<Cliente> achados = selecionar("SELECT " + COLUNAS + " FROM Cliente WHERE codigoDoCliente = ?", codigo);
        
        if (achados.isEmpty()) {
            throw new Exception("Cliente não existe no banco.");
        }
        
        return achados.get(0);
    }
    
    @Override
    public Cliente consultarPorDocumento(String documento) throws Exception {
        List<Cliente> achados = selecionar("SELECT " + COLUNAS + " FROM Cliente WHERE cpf_cnpj = ?", documento);
        
        if (achados.isEmpty()) {
            throw new Exception("Cliente com o seguinte documento: " + documento + " não encontrado no banco.");
        }
        
        return achados.get(0);
    }
    
    @Override
    public List<Cliente> buscar(String texto, String documento, String digitos) throws Exception {
        String sql = "SELECT " + COLUNAS + "FROM Cliente "
                   + "WHERE nome_razaoSocial ILIKE ? OR nomeSocial ILIKE ? OR cpf_cnpj = ? "
                   + "OR (telefone_ddd || telefone_numero) = ? OR telefone_numero = ? "
                   + "ORDER BY nome_razaoSocial";
        
        return selecionar(sql, "%" + texto + "%", "%" + texto + "%", documento, digitos, digitos);
    }
    
    @Override
    public List<Cliente> listagemDeClientes() throws Exception {
        return selecionar("SELECT " + COLUNAS
                          + " FROM Cliente "
                          + "ORDER BY nome_razaoSocial");
    }
    
    private List<Cliente> selecionar(String sql, Object... params) throws Exception {
        List<Cliente> lista = new ArrayList<>();
        
        try (Connection conexao = ConexaoBD.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(paraCliente(rs));
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao consultar os clientes; " + erro.getMessage());
        }
        
        return lista;
    }
    
    private Cliente paraCliente(ResultSet rs) throws SQLException {
        int codigo = rs.getInt("codigoDoCliente");
        
        if (rs.getString("tipoCliente").equals("PF")) {
            return new PessoaFisica(codigo, rs.getString("nome_razaoSocial"), rs.getString("razaoSocial"),
                                     rs.getString("cpf_cnpj"), rs.getString("telefone_ddd"), rs.getString("telefone_numero"));
        }
        
        return new PessoaJuridica(codigo, rs.getString("nome_razaoSocial"), rs.getString("cpf_cnpj"),
                                   rs.getString("telefone_ddd"), rs.getString("telefone_numero"));
    }
}
