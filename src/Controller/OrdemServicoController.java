package Controller;

import Persistence.IClienteCRUD;
import Persistence.IOrdemServicoCRUD;

public class OrdemServicoController {
    public static final String TERMO_DE_RISCO =
            "Texto ilustrativo. O cliente declara que tomou ciência das avarias e dos itens recebidos registrados "
            + "nesta ordem e dos riscos de manipulação informados pelo técnico.";
    
    private final IOrdemServicoCRUD crud;
    private final IClienteCRUD crudClientes;
    
    
}
