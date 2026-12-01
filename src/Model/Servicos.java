package Model;

public class Servicos {
    private int codigoDoServico;
    private String descricaoDoServico;
    private double valorServico;

    public Servicos(String descricaoDoServico, double valorServico) {
        this.descricaoDoServico = descricaoDoServico;
        this.valorServico = valorServico;
    }

    public Servicos(double valorServico) {
        this.valorServico = valorServico;
       
        
    }
    
    public int getCodigoDoServico() { return codigoDoServico; }
    public String getDescricaoDoServico() { return descricaoDoServico; }
    public double getValorServico() { return valorServico; }
    
    public void setCodigoDoServico(int codigoDoServico) { this.codigoDoServico = codigoDoServico; }
    public void setDescricaoDoServico(String descricaoDoServico) { this.descricaoDoServico = descricaoDoServico; }
    public void setValorServico(double valorServico) { this.valorServico = valorServico; }
    
    public String getCodigoFormatado() { return String.format("S-%03d", codigoDoServico); }
    
    @Override
    public String toString() { return descricaoDoServico; }
}
