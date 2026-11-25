package Persistence;

import Model.Equipamento;
import java.util.List;

public interface IEquipamentoCRUD {
    public void incluir(Equipamento objEquipamento) throws Exception;
    public Equipamento consultar(int codigo) throws Exception;
    public Equipamento consultarPorSerie(String numeroDeSerie) throws Exception;
    public void alterar(Equipamento objEquipamento) throws Exception;
    public List<Equipamento> listagemDeEquipamentos() throws Exception;
}

