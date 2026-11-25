package Persistence;

import Model.Servicos;
import java.util.List;

public interface IServicosCRUD {
    public void incluir(Servicos objServico) throws Exception;
    public Servicos consultar(int codigo) throws Exception;
    public void alterar(Servicos objServico) throws Exception;
    public List<Servicos> buscar(String descricao) throws Exception;
    public List<Servicos> listagemDeServicos() throws Exception;
}
