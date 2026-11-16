package Model;

import Controller.NumeroIncorretoException;

public class PessoaFisica extends Cliente {
    private String cpf;
    private String nomeCompleto;
    private String nomeSocial;
    
    public PessoaFisica(int codigoCliente, int ddd, String numero, String cpf, String nomeCompleto) throws NumeroIncorretoException {
        super(codigoCliente, ddd, numero);
        this.cpf = cpf;
        this.nomeCompleto = nomeCompleto;
    }
    
    public PessoaFisica(int codigoCliente, int ddd, String numero, String cpf, String nomeCompleto, String nomeSocial) throws NumeroIncorretoException {
        super(codigoCliente, ddd, numero);
        this.cpf = cpf;
        this.nomeCompleto = nomeCompleto;
        this.nomeSocial = nomeSocial;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public String nomeCompleto() {
        return nomeCompleto;
    }
    
    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }
    
    public String getNomeSocial() {
        return nomeSocial;
    }
    
    public void setNomeSocial(String nomeSocial) {
        this.nomeSocial = nomeSocial;
    }
}
