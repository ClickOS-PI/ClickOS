package Model;

public class PecaOS {
    private OrdemServico numeroOS;
    private Pecas codigoDaPeca;
    private int quantidade;
    
    public PecaOS(OrdemServico numeroOS, Pecas peca, int quantidade) {
        this.numeroOS = numeroOS;
        this.codigoDaPeca = peca;
        this.quantidade = quantidade;
    }
    
    public Pecas getPeca() { return codigoDaPeca; }
    public int getQuantidade() { return quantidade; }
    
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    
    public double getSubtotal() {
        return codigoDaPeca.getValorUnitario() * quantidade;
    }
}
