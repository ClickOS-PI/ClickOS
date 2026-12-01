package Persistence;

import Model.Pecas;
import java.util.List;

public interface IPecasCRUD {
    public void incluir(Pecas objPeca) throws Exception;
    public void alterar(Pecas objPeca) throws Exception;
    public Pecas consultar(int codigo) throws Exception;
    public List<Pecas> buscar(String nome) throws Exception;
    public List<Pecas> listagemDePecas() throws Exception;
}
