package Model;

public class PessoaFisica extends Cliente {
    private String cpf;
    private String nomeCompleto;
    private String nomeSocial;

    public PessoaFisica(int codigoDoCliente, String nomeCompleto, String nomeSocial, 
            String cpf, String telefone_DDD, String telefone_Numero) {
        super(codigoDoCliente, telefone_DDD, telefone_Numero);
        this.cpf = cpf;
        this.nomeCompleto = nomeCompleto;
        this.nomeSocial = nomeSocial;
    }
    
    public String getCPF() { return cpf; }
    public String getNomeCompleto() { return nomeCompleto; }
    public String getNomeSocial() { return nomeSocial; }
    
    public void setCPF(String cpf) { this.cpf = cpf; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }
    public void setNomeSocial(String nomeSocial) { this.nomeSocial = nomeSocial; }
    
    @Override
    public String getDocumento() { return cpf; }
    
    public String getNomeExibicao() {
        if (!nomeSocial.isEmpty()) {
            return nomeSocial;
        }
        
        return nomeCompleto;
    }
    
}
