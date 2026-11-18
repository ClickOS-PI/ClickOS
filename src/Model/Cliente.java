package Model;

public abstract class Cliente {

    protected int codigoCliente;
    protected String ddd;
    protected String numero;
    
    public Cliente(int codigoCliente, String ddd, String numero) {
        this.ddd = ddd;
        this.numero = numero;
    }
    
    public int getCodigoCliente() { return codigoCliente; }
    public String ddd() { return ddd; }
    public String numero() { return numero; }
    
    public void setCodigoCliente(int codigoCliente) { this.codigoCliente = codigoCliente; }
    public void setDDD(String ddd) { this.ddd = ddd; }
    public void setNumero(String numero) { this.numero = numero; }
    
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
