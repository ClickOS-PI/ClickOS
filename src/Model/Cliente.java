package Model;

public abstract class Cliente {

    private int codigoDoCliente;
    private String tipoCliente;
    private String telefone_DDD;
    private String telefone_Numero;
    
    public Cliente(String tipoCliente, String telefone_DDD, String telefone_Numero) {
        this.tipoCliente = tipoCliente;
        this.telefone_DDD = telefone_DDD;
        this.telefone_Numero = telefone_Numero;
    }
    
    public int getCodigoDoCliente() { return codigoDoCliente; }
    public String getTipoCliente() { return tipoCliente; }
    public String getTelefone_DDD() { return telefone_DDD; }
    public String getTelefone_Numero() { return telefone_Numero; }
    
    public void setCodigoDoCliente(int codigoDoCliente) { this.codigoDoCliente = codigoDoCliente; }
    public void setTipoCliente(String tipoCliente) { this.tipoCliente = tipoCliente; }
    public void setTelefone_DDD(String telefone_DDD) { this.telefone_DDD = telefone_DDD; }
    public void setTelefone_Numero(String telefone_Numero) { this.telefone_Numero = telefone_Numero; }
    
    public String getTelefoneFormatado(String ddd, String numero) {
        if (numero == null || numero.length() != 9) {
            return "(" + ddd + ") " + numero;
        }
        
        return "(" + ddd + ")" + numero.substring(0,5) + "-" + numero.substring(5);
    }
    
    public abstract String getDocumento();
    public abstract String getNomeExibicao();
    
    @Override
    public String toString() { return getNomeExibicao(); }
}
