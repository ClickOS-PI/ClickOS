package Controller;

import Model.Tecnico;
import Persistence.ITecnicoCRUD;
import java.util.List;

public class TecnicoController {
    private final ITecnicoCRUD crud;

    public TecnicoController(ITecnicoCRUD crud) {
        this.crud = crud;
    }
    
    public Tecnico incluir(String nome, String cargo) throws Exception {
        Validador.obrigatorio(nome, "Informe o nome do técnico.");
        Validador.opcional(cargo);
        
        Tecnico tecnico = new Tecnico(nome.trim(), cargo.trim());
        
        crud.incluir(tecnico);
        return tecnico;
    }
    
    public void alterar(Tecnico tecnico, String nome, String cargo) throws Exception {
        Validador.obrigatorio(nome, "Informe o nome do técnico.");
        Validador.opcional(cargo);
        
        tecnico.setNomeCompleto(nome.trim());
        tecnico.setCargo(cargo.trim());
        
        crud.alterar(tecnico);
    }
    
    public List<Tecnico> buscar(String nome) throws Exception {
        if (nome == null || nome.trim().isEmpty()) {
            return crud.listagemDeTecnicos();
        }
        
        return crud.buscar(nome);
    }
    
    public List<Tecnico> listar() throws Exception {
        return crud.listagemDeTecnicos();
    }
}
