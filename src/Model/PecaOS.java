package Model;

public class PecaOS {
    private Pecas peca;
    private int quantidade;
    private double valorUnitarioPraticado;
    
    public PecaOS(Pecas peca, int quantidade, double valorUnitarioPraticado) {
        this.peca = peca;
        this.quantidade = quantidade;
        this.valorUnitarioPraticado = valorUnitarioPraticado;
    }
    
    public Pecas getPeca() { return peca; }
    public int getQuantidade() { return quantidade; }
    public double getValorUnitarioPraticado() { return valorUnitarioPraticado; }
    
    public void setPeca(Pecas peca) { this.peca = peca; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setValorUnitarioPraticado(double valorUnitarioPraticado) { this.valorUnitarioPraticado = valorUnitarioPraticado; }
    
    public double getSubtotal() {
        return valorUnitarioPraticado * quantidade;
    }
}
