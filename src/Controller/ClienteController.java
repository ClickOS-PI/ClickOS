package Controller;

import Model.Cliente;
import Model.PessoaFisica;
import Model.PessoaJuridica;
import Persistence.IClienteCRUD;
import java.util.List;

public class ClienteController {
    private final IClienteCRUD crud;

    public ClienteController(IClienteCRUD crud) {
        this.crud = crud;
    }
    
    public Cliente incluir(String tipo, String nome, String nomeSocial, String documento,
    String ddd, String numero) throws Exception {
        boolean pessoaFisica = tipo.equals("PF");
        String documentoTemp = validar(pessoaFisica, 0, nome, documento, ddd, numero);
        
        Cliente cliente;
        
        if (pessoaFisica) {
            cliente = new PessoaFisica(0, nome.trim(), Validador.opcional(nomeSocial), documentoTemp, ddd.trim(), numero.trim());
        } else {
            cliente = new PessoaJuridica(0, nome.trim(), documentoTemp, ddd.trim(), numero.trim());
        }
        
        crud.incluir(cliente);
        
        return cliente;
    }
    
    public void alterar(Cliente cliente, String nome, String nomeSocial, String documento,
            String ddd, String numero) throws Exception {
        boolean pessoaFisica = cliente instanceof PessoaFisica;
        String documentoTemp = validar(pessoaFisica, cliente.getCodigoDoCliente(), nome, documento, ddd, numero);
        
        if (pessoaFisica) {
            PessoaFisica pf = (PessoaFisica) cliente;
            
            pf.setNomeCompleto(nome.trim());
            pf.setNomeSocial(Validador.opcional(nomeSocial));
            pf.setCPF(documentoTemp);
        } else {
            PessoaJuridica pj = (PessoaJuridica) cliente;
            
            pj.setRazaoSocial(nome.trim());
            pj.setCNPJ(documentoTemp);
        }
        
        cliente.setTelefone_DDD(ddd.trim());
        cliente.setTelefone_Numero(numero.trim());
        
        crud.alterar(cliente);
    }
    
    public List<Cliente> buscar(String termo) throws Exception {
        Validador.obrigatorio(termo, "Digite um nome, CPF, CNPJ ou telefone para buscar.");
        
        return crud.buscar(termo.trim(), Validador.somenteLetrasEDigitos(termo), Validador.somenteDigitos(termo));
    }
    
    public List<Cliente> listar() throws Exception {
        return crud.listagemDeClientes();
    }
    
    private String validar(boolean PessoaFisica, int codigoAtual, String nome,
            String documento, String ddd, String numero) throws Exception {
        String documentoTemp = Validador.obrigatorio(Validador.somenteLetrasEDigitos(documento), "Informe o CPF/CNPJ do cliente.");
        
        if (PessoaFisica) {
            Validador.obrigatorio(nome, "Informe o nome completo do cliente.");
        } else {
            Validador.obrigatorio(nome, "Informe a razão social do cliente.");
        }
        
        if (PessoaFisica && !validarCPF(documentoTemp)) {
            throw new IllegalArgumentException("CPF inválido. \nPor favor informe um novo CPF!");
        }
        
        if(!PessoaFisica && !validarCNPJ(documentoTemp)) {
            throw new IllegalArgumentException("CNPJ inválido. \nPor favor informe um novo CNPJ!");
        }
        
        validarTelefone(ddd, numero);
        
        Cliente existente = crud.consultarPorDocumento(documentoTemp);
        
        if (existente != null && existente.getCodigoDoCliente() != codigoAtual) {
            throw new IllegalArgumentException("Já existe um cliente cadastrado com este documento.");
        }
        
        return documentoTemp;
    }

    private static void validarTelefone(String ddd, String numero) {
        String dddTemp = Validador.obrigatorio(ddd, "Informe o DDD do telefone.");
        String numeroTemp = Validador.obrigatorio(numero, "Informe o numero do telefone.");

        if (dddTemp.length() != 2 || Validador.somenteDigitos(dddTemp).length() != 2) {
            throw new IllegalArgumentException("DDD inválido: Informe somente 2 dígitos.\nPor favor informe um novo DDD!");
        }

        if (numeroTemp.length() != 9 || !numeroTemp.startsWith("9")
                || Validador.somenteDigitos(numeroTemp).length() != 9) {
            throw new IllegalArgumentException("Número inválido: Informe no padrão necessário (9XXXXXXXX).\nPor favor informe um novo número!");
        }
    }

    private static boolean validarCPF(String cpf) {
        String cpfTemp = Validador.obrigatorio(Validador.somenteLetrasEDigitos(cpf), "Informe o CPF do cliente.");

        if (cpfTemp.length() != 11 || Validador.somenteDigitos(cpfTemp).length() != 11
                || Validador.todosIguais(cpfTemp)) {
            return false;
        }

        char digito10 = '0';
        char digito11 = '0';

        for (int pesoInicial = 10; pesoInicial <= 11; pesoInicial++) {
            int somaNumeros = 0;
            int peso = pesoInicial;
            int limite = pesoInicial - 1;

            for (int i = 0; i < limite; i++) {
                int numero = cpfTemp.charAt(i) - '0';

                somaNumeros += (numero * peso);

                peso--;
            }

            int resultado = 11 - (somaNumeros % 11);

            char digitoCalculado;

            if (resultado == 10 || resultado == 11) {
                digitoCalculado = '0';
            } else {
                digitoCalculado = (char) (resultado + '0');
            }

            if (pesoInicial == 10) {
                digito10 = digitoCalculado;
            } else {
                digito11 = digitoCalculado;
            }
        }

        return (digito10 == cpfTemp.charAt(9) && digito11 == cpfTemp.charAt(10));
    }

    private static boolean validarCNPJ(String cnpj) {
        String cnpjTemp = Validador.obrigatorio(Validador.somenteLetrasEDigitos(cnpj), "Informe o CNPJ do cliente.");

        if (cnpjTemp.length() != 14 || Validador.todosIguais(cnpjTemp)) {
            return false;
        }

        char digito13 = '0';
        char digito14 = '0';

        for (int pesoInicial = 13; pesoInicial <= 14; pesoInicial++) {
            int somaNumeros = 0;
            int peso = pesoInicial;
            int limite = pesoInicial + 7;

            for (int i = 0; i < limite; i++) {
                int numero = cnpjTemp.charAt(i) - 48;

                somaNumeros += (numero * peso);

                peso--;

                if (peso < 2) {
                    peso = 9;
                }
            }
            int resultado = 11 - (somaNumeros % 11);
            
            char digitoCalculado;
            
            if (resultado == 10 || resultado == 11) {
                digitoCalculado = '0';
            } else {
                digitoCalculado = (char) (resultado + 48);
            }
            
            if (pesoInicial == 13) {
                digito13 = digitoCalculado;
            } else {
                digito14 = digitoCalculado;
            }
        }
        
        return (digito13 == cnpjTemp.charAt(12) && digito14 == cnpjTemp.charAt(13));
    }
}
