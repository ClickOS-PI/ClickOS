package Model;

public class Pecas {

    private int codigoDaPeca;
    private String nomeDaPeca;
    private String descricaoPeca;
    private double valorUnitario;

    public Pecas(String nomePeca, String descricaoPeca, double valorUnitario) {
        this.nomeDaPeca = nomePeca;
        this.descricaoPeca = descricaoPeca;
        this.valorUnitario = valorUnitario;
    }
    
    public int getCodigoDaPeca() { return codigoDaPeca; }
    public String getNomeDaPeca() { return nomeDaPeca; }
    public String getDescricaoPeca() { return descricaoPeca; }
    public double getValorUnitario() { return valorUnitario; }
    
    public void setCodigoDaPeca(int codigoDaPeca) { this.codigoDaPeca = codigoDaPeca; }
    public void setNomeDaPeca(String nomeDaPeca) { this.nomeDaPeca = nomeDaPeca; }
    public void setDescricaoPeca(String descricaoPeca) { this.descricaoPeca = descricaoPeca; }
    public void setValorUnitario(double valorUnitario) { this.valorUnitario = valorUnitario; }
    
    public String getCodigoFormatado() {
        return String.format("P-%03d", codigoDaPeca);
    }
    
    @Override
    public String toString() { return nomeDaPeca; }
}
