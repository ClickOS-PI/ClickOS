package Persistence;

import Model.OrdemServico;
import Model.PecaOS;
import Model.ServicoOS;
import java.util.List;

public interface IOrdemServicoCRUD {
    public void incluir(OrdemServico objOS) throws Exception;
    public OrdemServico consultar(int numeroOS) throws Exception;
    public void alterarRelato(OrdemServico objOS) throws Exception;
    public void alterarStatus(OrdemServico objOS) throws Exception;
    public void alterarValor(OrdemServico objOS) throws Exception;
    
    public void incluirServico(int numeroOS, ServicoOS item) throws Exception;
    public void excluirServico(int numeroOS, ServicoOS item) throws Exception;
    public void incluirPeca(int numeroOS, PecaOS item) throws Exception;
    public void excluirPeca(int numeroOS, PecaOS item) throws Exception;
    public void alterarQuantidadePeca(int numeroOS, PecaOS item) throws Exception;
    
    public List<OrdemServico> listagemDeOrdens() throws Exception;
}
