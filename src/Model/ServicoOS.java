package Model;

public class ServicoOS {
    private Servicos servico;
    private Tecnico tecnico;
    private double valorServico;

    public ServicoOS(Servicos servico, Tecnico tecnico, double valorServico) {
        this.servico = servico;
        this.tecnico = tecnico;
        this.valorServico = valorServico;
    }
    
    public Servicos getServico() { return servico; }
    public Tecnico getTecnico() { return tecnico; }
    public double getValorServico() { return valorServico; }
    
    public void setServico(Servicos servico) { this.servico = servico; }
    public void setTecnico(Tecnico tecnico) { this.tecnico = tecnico; }
    public void setServico(double valorServico) { this.valorServico = valorServico; }
}
