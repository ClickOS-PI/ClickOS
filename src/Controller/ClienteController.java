package Controller;

import Model.Cliente;
import Model.PessoaFisica;
import Model.PessoaJuridica;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ClienteController {

    private final List<Cliente> clientes = new ArrayList<>();
    private int proximoCodigo = 1;

    public Cliente cadastrar(boolean pessoaFisica, boolean pessoaJuridica,
            String nome, String nomeSocial, String documento,
            String ddd, String telefone) {

        if (!pessoaFisica && !pessoaJuridica) {
            throw new IllegalArgumentException("Selecione o tipo de pessoa.");
        }
        if (nome.isBlank()) {
            throw new IllegalArgumentException("Preencha o Nome completo / Razão Social.");
        }
        if (documento.isBlank()) {
            throw new IllegalArgumentException("Preencha o CPF / CNPJ.");
        }
        if (ddd.isBlank()) {
            throw new IllegalArgumentException("Preencha o DDD.");
        }
        if (telefone.isBlank()) {
            throw new IllegalArgumentException("Preencha o Telefone.");
        }

        

        int codigo = proximoCodigo++;
        Cliente cliente = pessoaFisica
                ? new PessoaFisica(codigo, nome, nomeSocial == null ? "" : nomeSocial,
                        documento, ddd, telefone)
                : new PessoaJuridica(codigo, nome, documento, ddd, telefone);

        clientes.add(cliente);   
        return cliente;
    }

    public List<Cliente> listar() {
        return Collections.unmodifiableList(clientes);
    }

    
    public List<Cliente> buscar(String texto) {
        String t = texto == null ? "" : texto.trim().toLowerCase();
        List<Cliente> achados = new ArrayList<>();
        for (Cliente c : clientes) {
            if (t.isEmpty()
                    || c.getNomeExibicao().toLowerCase().contains(t)
                    || c.getDocumento().toLowerCase().contains(t)) {
                achados.add(c);
            }
        }
        return achados;
        //teste
    }
}
