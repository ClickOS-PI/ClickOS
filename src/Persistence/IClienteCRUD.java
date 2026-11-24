package Persistence;

import Model.Cliente;
import java.util.List;

public interface IClienteCRUD {
    public Cliente consultarPorDocumento(String documento) throws Exception;
    public List<Cliente> listagemDeClientes() throws Exception;
}
