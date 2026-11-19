package Model;

public class ServicoOS {
    private OrdemServico numeroOS;
    private Servicos codigoDoServico;
    private Tecnico codigoDoTecnico;

    public ServicoOS(OrdemServico numeroOS, Servicos codigoDoServico, Tecnico codigoDoTecnico) {
        this.numeroOS = numeroOS;
        this.codigoDoServico = codigoDoServico;
        this.codigoDoTecnico = codigoDoTecnico;
    }
    
    public OrdemServico getNumeroOS() { return numeroOS; }
    public Servicos getCodigoDoServico() { return codigoDoServico; }
    public Tecnico codigoDoTecnico() { return codigoDoTecnico; }
    
    public void setNumeroOS(OrdemServico numeroOS) { this.numeroOS = numeroOS; }
    public void setCodigoDoServico(Servicos codigoDoServico) { this.codigoDoServico = codigoDoServico; }
    public void setCodigoDoTecnico(Tecnico codigoDoTecnico) { this.codigoDoTecnico = codigoDoTecnico; }
}
