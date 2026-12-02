package Controller;

import Model.Equipamento;
import Persistence.IEquipamentoCRUD;
import java.util.List;

public class EquipamentoController {
    private final IEquipamentoCRUD crud;

    public EquipamentoController(IEquipamentoCRUD crud) {
        this.crud = crud;
    }
    
    public Equipamento incluir(String tipo, String marca, String modelo, String serie) throws  Exception {
        validar(tipo, marca, modelo);
        String numeroDeSerie = Validador.opcional(serie);
        conferirSerie(numeroDeSerie, 0);
        
        Equipamento equipamento = new Equipamento(tipo.trim(), marca.trim(), modelo.trim(), numeroDeSerie);
        
        crud.incluir(equipamento);
        return equipamento;
    }
    
    public void alterar(Equipamento equipamento, String tipo, String marca, String modelo, String serie) throws Exception {
        validar(tipo, marca, modelo);
        String numeroDeSerie = Validador.opcional(serie);
        conferirSerie(numeroDeSerie, equipamento.getCodigoDoEquipamento());
        
        equipamento.setTipo(tipo.trim());
        equipamento.setMarca(marca.trim());
        equipamento.setModelo(modelo.trim());
        equipamento.setNumeroDeSerie(numeroDeSerie.trim());
        
        crud.alterar(equipamento);
    }
    
    public List<Equipamento> listar() throws Exception {
        return crud.listagemDeEquipamentos();
    }
    
    private void validar(String tipo, String marca, String modelo) {
        Validador.obrigatorio(tipo, "Informe o tipo.");
        Validador.obrigatorio(marca, "Informe a marca.");
        Validador.obrigatorio(modelo, "Informe o modelo.");
    }
    
    private void conferirSerie(String serie, int codigoAtual) throws Exception {
        Validador.opcional(serie);
        
        Equipamento existente = crud.consultarPorSerie(serie);
        
        if (existente != null && existente.getCodigoDoEquipamento() != codigoAtual) {
            throw new IllegalArgumentException("Já existe um equipamento com este número de serie.");
        }
    }
}
