package Model;

public class ServicoOS {
    private OrdemServico numeroOS;
    private Servicos servico;
    private Tecnico tecnico;

    public ServicoOS(OrdemServico numeroOS, Servicos servico, Tecnico tecnico) {
        this.numeroOS = numeroOS;
        this.servico = servico;
        this.tecnico = tecnico;
    }
    
    public OrdemServico getNumeroOS() { return numeroOS; }
    public Servicos getServico() { return servico; }
    public Tecnico getTecnico() { return tecnico; }
    
    public void setNumeroOS(OrdemServico numeroOS) { this.numeroOS = numeroOS; }
    public void setServico(Servicos servico) { this.servico = servico; }
    public void setTecnico(Tecnico tecnico) { this.tecnico = tecnico; }
}
