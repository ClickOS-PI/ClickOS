package Model;

public class Servico {
    private int codigoDoServico;
    private String descricaoDoServico;
    private double valorServico;

    public Servico(String descricaoDoServico, double valorServico) {
        this.descricaoDoServico = descricaoDoServico;
        this.valorServico = valorServico;
    }

    public Servico(double valorServico) {
        this.valorServico = valorServico;
    }
    
    
}
