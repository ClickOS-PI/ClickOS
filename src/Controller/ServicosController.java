package Controller;

import Model.Servicos;
import Persistence.IServicosCRUD;
import java.util.List;

public class ServicosController {
    private final IServicosCRUD crud;

    public ServicosController(IServicosCRUD crud) {
        this.crud = crud;
    }
    
    public Servicos incluir(String descricao, String valorTexto) throws Exception {
        Validador.obrigatorio(descricao, "Informe a descrição do serviço.");
        double valor = Validador.lerValor(valorTexto, "valor do serviço.");
        
        Servicos servico = new Servicos(descricao.trim(), valor);
        
        crud.incluir(servico);
        return servico;
    }
    
    public void alterar(Servicos servico, String descricao, String valorTexto) throws Exception {
        Validador.obrigatorio(valorTexto, "Informe a descrição do serviço.");
        double valor = Validador.lerValor(valorTexto, "valor do serviço");
        
        servico.setDescricaoDoServico(descricao.trim());
        servico.setValorServico(valor);
        
        crud.alterar(servico);
    }
    
    public List<Servicos> buscar(String descricao) throws Exception {
        if (descricao == null || descricao.trim().isEmpty()) {
            return crud.listagemDeServicos();
        }
        
        return crud.buscar(descricao);
    }
    
    public List<Servicos> listar() throws Exception {
        return crud.listagemDeServicos();
    }
}
