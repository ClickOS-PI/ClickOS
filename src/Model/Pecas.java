package Model;

public class Pecas {

    private int codigoDaPeca;
    private String nomeDaPeca;
    private double valorUnitario;

    public Pecas(int codigoPeca, String nomePeca, String descricaoPeca, double valorUnitario) {
        this.nomeDaPeca = nomePeca;
        this.valorUnitario = valorUnitario;
    }
    
    public int getCodigoDaPeca() { return codigoDaPeca; }
    public String getNomeDaPeca() { return nomeDaPeca; }
    public double getValorUnitario() { return valorUnitario; }
    
    public void setCodigoDaPeca(int codigoDaPeca) { this.codigoDaPeca = codigoDaPeca; }
    public void setNomeDaPeca(String nomeDaPeca) { this.nomeDaPeca = nomeDaPeca; }
    public void setValorUnitario(double valorUnitario) { this.valorUnitario = valorUnitario; }
    
    public String getCodigoFormatado() {
        return String.format("P-%03d", codigoDaPeca);
    }
    
    @Override
    public String toString() { return nomeDaPeca; }
}
