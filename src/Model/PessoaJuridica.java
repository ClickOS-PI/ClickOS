package Model;

public class PessoaJuridica extends Cliente{
    private String cnpj;
    private String razaoSocial;

    public PessoaJuridica(String cnpj, String razaoSocial, String tipoCliente, String telefone_DDD, String telefone_Numero) {
        super(tipoCliente, telefone_DDD, telefone_Numero);
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }
    
    public String getCNPJ() { return cnpj; }
    public String getRazaoSocial() { return razaoSocial; }
    
    public void setCNPJ(String cnpj) { this.cnpj = cnpj; }
    public void setRazaoSocial(String razaoSocial) { this.razaoSocial = razaoSocial; }
    
    @Override
    public String getDocumento() { return cnpj; }
    
    public String getNomeExibicao() { return razaoSocial; }
}
