package Persistence;

import BancoDeDados.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import Model.Cliente;
import Model.Equipamento;
import Model.PecaOS;
import Model.ServicoOS;
import Model.OrdemServico;
import Model.Pecas;
import Model.Servicos;
import Model.Tecnico;

public class OrdemServicoDAO implements IOrdemServicoCRUD {

    private static final String COLUNAS
            = "numeroOS, dataDeAbertura, dataDePrevisao, avariasNaEntrada, "
            + "itensRecebidos, status, descricaoDoProblema, valorEstimado, termoDeRiscoAceito,"
            + "dataDeConclusao, codigoDoCliente, codigoDoEquipamento";

    private final IClienteCRUD clientes;
    private final IEquipamentoCRUD equipamentos;

    public OrdemServicoDAO(IClienteCRUD clientes, IEquipamentoCRUD equipamentos) {
        this.clientes = clientes;
        this.equipamentos = equipamentos;
    }

    @Override
    public void incluir(OrdemServico objOS) throws Exception {
        String sql = "INSERT INTO OrdemServico("
                + "dataDeAbertura, "
                + "dataDePrevisao, "
                + "avariasNaEntrada, "
                + "itensRecebidos, "
                + "status, "
                + "descricaoDoProblema, "
                + "valorEstimado, "
                + "termoDeRiscoAceito, "
                + "codigoDoCliente, "
                + "codigoDoEquipamento) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) "
                + "RETURNING numeroOS";

        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            colocarData(ps, 1, objOS.getDataDeAbertura());
            colocarData(ps, 2, objOS.getDataDePrevisao());
            ps.setString(3, objOS.getAvariasNaEntrada());
            ps.setString(4, objOS.getItensRecebidos());
            ps.setString(5, objOS.getStatus());
            ps.setString(6, objOS.getDescricaoDoProblema());
            ps.setDouble(7, objOS.getValorEstimado());
            ps.setBoolean(8, objOS.getTermoDeRiscoAceito());
            ps.setInt(9, objOS.getCliente().getCodigoDoCliente());
            ps.setInt(10, objOS.getEquipamento().getCodigoDoEquipamento());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    objOS.setNumeroOS(rs.getInt(1));
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao gravar a ordem de serviço: " + erro.getMessage());
        }
    }

    @Override
    public void alterarRelato(OrdemServico objOS) throws Exception {
        executar("UPDATE OrdemServico"
                + "SET descricaoDoProblema = ? "
                + "WHERE numeroOS = ?", objOS.getDescricaoDoProblema(), objOS.getNumeroOS());
    }

    @Override
    public void alterarStatus(OrdemServico objOS) throws Exception {
        String sql = "UPDATE OrdemServico"
                + "SET status = ?, dataConclusao = ? "
                + "WHERE numeroOS = ?";

        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, objOS.getStatus());
            colocarData(ps, 2, objOS.getDataDeConclusao());
            ps.setInt(3, objOS.getNumeroOS());

            if (ps.executeUpdate() == 0) {
                throw new Exception("Ordem de serviço não existe no banco.");
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao atualizar o status da ordem de serviço: " + erro.getMessage());
        }
    }

    @Override
    public void alterarValor(OrdemServico objOS) throws Exception {
        executar("UPDATE OrdemServico "
                + "SET valorEstimado = ? "
                + "WHERE numeroOS = ?", objOS.getValorEstimado(), objOS.getNumeroOS());
    }

    @Override
    public void incluirServico(int numeroOS, ServicoOS servico) throws Exception {
        executar("INSERT INTO ServicoOS("
                + "numeroOS, "
                + "codigoDoServico, "
                + "codigoDoTecnico, "
                + "valorServicoPraticado) "
                + "VALUES (?, ?, ?, ?)",
                numeroOS, servico.getServico().getCodigoDoServico(), servico.getTecnico().getCodigoDoTecnico(), servico.getValorServico());
    }

    @Override
    public void excluirServico(int numeroOS, ServicoOS servico) throws Exception {
        executar("DELETE FROM ServicoOS "
                + "WHERE numeroOS = ?  AND codigoDoServico = ? AND codigoDoTecnico = ?",
                numeroOS, servico.getServico().getCodigoDoServico(), servico.getTecnico().getCodigoDoTecnico());
    }

    @Override
    public void incluirPeca(int numeroOS, PecaOS peca) throws Exception {
        executar("INSERT INTO PecaOS("
                + "numeroOS, "
                + "codigoDaPeca, "
                + "quantidade, "
                + "valorUnitarioPraticado) "
                + "VALUES (?, ?, ?, ?)",
                numeroOS, peca.getPeca().getCodigoDaPeca(), peca.getQuantidade(), peca.getValorUnitarioPraticado());
    }

    @Override
    public void excluirPeca(int numeroOS, PecaOS peca) throws Exception {
        executar("DELETE FROM PecaOS "
                + "WHERE numeroOS = ? AND codigoDaPeca = ?",
                numeroOS, peca.getPeca().getCodigoDaPeca());
    }

    @Override
    public void alterarQuantidadePeca(int numeroOS, PecaOS peca) throws Exception {
        executar("UPDATE PecaOS"
                + "SET quantidade = ? "
                + "WHERE numeroOS = ? AND codigoDaPeca = ?",
                peca.getQuantidade(), numeroOS, peca.getPeca().getCodigoDaPeca());
    }

    @Override
    public OrdemServico consultar(int numeroOS) throws Exception {
        List<OrdemServico> achadas = selecionar("SELECT " + COLUNAS + " FROM OrdemServico "
                + "WHERE numeroOS = ?",
                numeroOS);

        if (achadas.isEmpty()) {
            throw new Exception("Ordem de serviço não existe no banco.");
        }

        OrdemServico os = achadas.get(0);
        carregarItens(os);

        return os;
    }

    @Override
    public List<OrdemServico> listagemDeOrdens() throws Exception {
        return selecionar("SELECT " + COLUNAS + " FROM OrdemServico "
                + "ORDER BY numeroOS");
    }

    private void executar(String sql, Object... params) throws Exception {
        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }

            ps.executeUpdate();
        } catch (SQLException erro) {
            throw new Exception("Erro ao gravar os dados da ordem de serviço: " + erro.getMessage());
        }
    }

    private void colocarData(PreparedStatement ps, int posicao, LocalDate data) throws Exception {
        if (data == null) {
            ps.setNull(posicao, Types.DATE);
        } else {
            ps.setObject(posicao, data);
        }
    }

    private List<OrdemServico> selecionar(String sql, Object... params) throws Exception {
        Map<Integer, Cliente> clientesPorCodigo = new HashMap<>();

        for (Cliente cliente : clientes.listagemDeClientes()) {
            clientesPorCodigo.put(cliente.getCodigoDoCliente(), cliente);
        }

        Map<Integer, Equipamento> equipamentosPorCodigo = new HashMap<>();

        for (Equipamento equipamento : equipamentos.listagemDeEquipamentos()) {
            equipamentosPorCodigo.put(equipamento.getCodigoDoEquipamento(), equipamento);
        }

        List<OrdemServico> lista = new ArrayList<>();

        try (Connection conexao = ConexaoBD.getConexao(); PreparedStatement ps = conexao.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cliente cliente = clientesPorCodigo.get(rs.getInt("codigoDoCliente"));
                    Equipamento equipamento = equipamentosPorCodigo.get(rs.getInt("codigoDoEquipamento"));

                    if (cliente == null || equipamento == null) {
                        throw new Exception("Dados inconsistentes: a OS " + rs.getInt("numeroOS")
                                + " aposta para cliente ou equipamento que não existem.");
                    }

                    OrdemServico os = new OrdemServico(rs.getInt("numeroOS"), cliente, equipamento,
                            rs.getString("descricaoDoProblema"), rs.getString("avariasNaEntrada"),
                            rs.getString("itensRecebidos"), rs.getObject("dataDePrevisao", LocalDate.class),
                            rs.getBoolean("termoDeRiscoAceito"));
                    os.setDataDeAbertura(rs.getObject("dataDeAbertura", LocalDate.class));
                    os.setDataDeConclusao(rs.getObject("dataDeConclusao", LocalDate.class));
                    os.setStatus(rs.getString("status"));
                    os.setValorEstimado(rs.getDouble("valorEstimado"));

                    lista.add(os);
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao consultar as ordens de serviço: " + erro.getMessage());
        }

        return lista;
    }

    private void carregarItens(OrdemServico os) throws Exception {
        String sqlServicos = "SELECT s.codigoDoServico, s.descricaoDoServico, s.valorServico, "
                           + "t.codigoDoTecnico, t.nomeCompleto, t.cargo, x.valorServicoPraticado "
                           + "FROM ServicoOS x "
                           + "JOIN Servicos s ON s.codigoDoServico = x.codigoDoServico "
                           + "JOIN tecnico t ON t.codigoDoTecnico = x.codigoDoTecnico "
                           + "WHERE x.numeroOS = ? "
                           + "ORDER BY s.descricaoDoServico";
        String sqlPecas = "SELECT p.codigoDaPeca, p.nomeDaPeca, p.descricaoDaPeca, p.valorUnitario, po.quantidade, po.valorUnitarioPraticado "
                        + "FROM PecaOS po JOIN pecas p ON p.codigoDaPeca = po.codigoDaPeca "
                        + "WHERE po.numeroOS = ? "
                        + "ORDER BY p.nomeDaPeca";

        try (Connection conexao = ConexaoBD.getConexao()) {
            try (PreparedStatement ps = conexao.prepareStatement(sqlServicos)) {
                ps.setInt(1, os.getNumeroOS());

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Servicos servico = new Servicos(rs.getString("descricaoDoServico"), rs.getDouble("valorServico"));
                        servico.setCodigoDoServico(rs.getInt("codigoDoServico"));

                        Tecnico tecnico = new Tecnico(rs.getString("nomeCompleto"), rs.getString("cargo"));
                        tecnico.setCodigoDoTecnico(rs.getInt("codigoDoTecnico"));

                        os.getServicos().add(new ServicoOS(servico, tecnico, rs.getDouble("valorServicoPraticado")));
                    }
                }
            }
            
            try (PreparedStatement ps = conexao.prepareStatement(sqlPecas)) {
                ps.setInt(1, os.getNumeroOS());
                
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Pecas peca = new Pecas(rs.getString("NomeDaPeca"), rs.getString("descricaoDaPeca"), rs.getDouble("valorUnitario"));
                        peca.setCodigoDaPeca(rs.getInt("codigoDaPeca"));
                        
                        os.getPecas().add(new PecaOS(peca, rs.getInt("quantidade"), rs.getDouble("valorUnitarioPraticado")));
                    }
                }
            }
        } catch (SQLException erro) {
            throw new Exception("Erro ao carregar os serviços e as peças da OS: " + erro.getMessage());
        }
    }
}
