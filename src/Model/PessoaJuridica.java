package Model;

import Controller.NumeroIncorretoException;

public class PessoaJuridica extends Cliente {
    
    private String cnpj;
    private String razaoSocial;
    
    public PessoaJuridica(int numeroCliente, int ddd, String numero, String cnpj, String razaoSocial) throws NumeroIncorretoException {
        super(numeroCliente, ddd, numero);
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }
    
    public String getCnpj() {
        return cnpj;
    }
    
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    
    public String razaoSocial() {
        return razaoSocial;
    }
    
    public void razaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }
}
