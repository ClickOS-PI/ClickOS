package Controller;

import Model.Pecas;
import Persistence.IPecasCRUD;
import java.util.List;

public class PecasController {
    private final IPecasCRUD crud;

    public PecasController(IPecasCRUD crud) {
        this.crud = crud;
    }
    
    public Pecas incluir(String nome, String descricao, String valorTexto) throws Exception {
        Validador.obrigatorio(nome, "Informe o nome da peça.");
        double valor = Validador.lerValor(valorTexto, "valor unitário");
        
        Pecas peca = new Pecas(nome.trim(), descricao.trim(), valor);
        
        crud.incluir(peca);
        return peca;
    }
    
    public void alterar(Pecas peca, String nome, String descricao, String valorTexto) throws Exception {
       Validador.obrigatorio(nome, "Informe o nome da peça.");
       Validador.opcional(descricao);
       double valor = Validador.lerValor(valorTexto, "valor unitário");
       
       peca.setNomeDaPeca(nome);
       peca.setDescricaoPeca(descricao);
       peca.setValorUnitario(valor);
       
       crud.alterar(peca);
    }
    
    public List<Pecas> buscar(String nome) throws Exception {
        if (nome == null || nome.trim().isEmpty()) {
            return crud.listagemDePecas();
        }
        
        return crud.buscar(nome);
    }
    
    public List<Pecas> listar() throws Exception {
        return crud.listagemDePecas();
    }
}
