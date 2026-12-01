package Persistence;

import Model.Cliente;
import java.util.List;

public interface IClienteCRUD {
    public void incluir(Cliente objCliente) throws Exception;
    public void alterar(Cliente objCliente) throws Exception;
    public Cliente consultar(int codigo) throws Exception;
    public Cliente consultarPorDocumento(String documento) throws Exception;
    public List<Cliente> buscar(String texto, String documento, String digitos) throws Exception;
    public List<Cliente> listagemDeClientes() throws Exception;
}
