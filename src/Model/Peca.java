package Model;

public class Peca {
    private int codigoPeca;
    private String nomePeca;
    private String descricaoPeca;
    private double valorUnitario;

    public Peca(int codigoPeca, String nomePeca, String descricaoPeca, double valorUnitario) {
        this.nomePeca = nomePeca;
        this.descricaoPeca = descricaoPeca;
        this.valorUnitario = valorUnitario;
    }

    public Peca(int codigoPeca, String nomePeca, double valorUnitario) {
        this.nomePeca = nomePeca;
        this.valorUnitario = valorUnitario;
    }
    
    public String getNomePeca() { return nomePeca; }
    public String getDescricaoPeca() { return descricaoPeca; }
    public double getValorUnitario() { return valorUnitario; }
    
    public void setNomePeca(String nomePeca) { this.nomePeca = nomePeca; }
    public void setDescricaoPeca(String descricaoPeca) { this.descricaoPeca = descricaoPeca; }
    public void setValorUnitario(double valorUnitario) { this.valorUnitario = valorUnitario; }
    
    public String getCodigoFormatado() {
        return String.format("P-%d", codigoPeca);
    }
    
    @Override
    public String toString() { return nomePeca; }
}
