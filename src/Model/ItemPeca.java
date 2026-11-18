package Model;

public class ItemPeca {
    private OrdemServico numeroOS;
    private Pecas codigoDaPeca;
    private int quantidade;
    
    public ItemPeca(OrdemServico numeroOS, Pecas peca, int quantidade) {
        this.numeroOS = numeroOS;
        this.codigoDaPeca = peca;
        this.quantidade = quantidade;
    }
    
    public Pecas getPeca() { return codigoDaPeca; }
    public int getQuantidade() { return quantidade; }
    
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    
    public double getSubtotal() {
        return Pecas.getValorUnitario() * quantidade;
    }
}
