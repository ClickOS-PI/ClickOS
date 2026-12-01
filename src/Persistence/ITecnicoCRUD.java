package Persistence;

import Model.Tecnico;
import java.util.List;

public interface ITecnicoCRUD {
    public void incluir(Tecnico objTecnico) throws Exception;
    public void alterar(Tecnico objTecnico) throws Exception;
    public Tecnico consultar(int codigo) throws Exception;
    public List<Tecnico> buscar(String nome) throws Exception;
    public List<Tecnico> listagemDeTecnicos() throws Exception;
}
