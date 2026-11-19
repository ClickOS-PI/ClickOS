package Model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdemServico {
    public static final String ORCAMENTO = "Orçamento";
    public static final String ABERTA = "Aberta";
    public static final String EM_ANDAMENTO = "Em andamento";
    public static final String CONCLUIDA = "Concluída";
    
    
    private int numeroOS;
    private LocalDate dataDeAbertura;
    private LocalDate dataDePrevisao;
    private LocalDate dataDeConclusao;
    private String avariasNaEntrada;
    private String itensRecebidos;
    private String status;
    private String descricaoDoProblema;
    private double valorEstimado;
    private boolean termoDeRiscoAceito = false;
    private Cliente codigoDoCliente;
    private Equipamento codigoDoEquipamento;
    private List<ServicoOS> servicos = new ArrayList<>();
    private List<PecaOS> pecas = new ArrayList<>();
    
    public OrdemServico(int numeroOS, Cliente codigoDoCliente, 
            Equipamento codigoDoEquipamento, String descricaoDoProblema,
            String avariasNaEntrada, String itensRecebidos, LocalDate dataDePrevisao,
            boolean termoDeRiscoAceito) {
        this.numeroOS = numeroOS;
        this.codigoDoCliente = codigoDoCliente;
        this.codigoDoEquipamento = codigoDoEquipamento;
        this.descricaoDoProblema = descricaoDoProblema;
        this.avariasNaEntrada = avariasNaEntrada;
        this.itensRecebidos = itensRecebidos;
        this.dataDePrevisao = dataDePrevisao;
        
        this.dataDeAbertura = LocalDate.now();
        this.status = ORCAMENTO;
    }
    
    public int getNumeroOS() { return numeroOS; }
    public LocalDate getDataDeAbertura() { return dataDeAbertura; }
    public LocalDate getDataDePrevisao() { return dataDePrevisao; }
    public LocalDate getDataDeConclusao() { return dataDeConclusao; }
    public String getAvariasNaEntrada() { return avariasNaEntrada; }
    public String getItensRecebidos() { return itensRecebidos; }
    public String getStatus() { return status; }
    public String getDescricaoDoProblema() { return descricaoDoProblema; }
    public double getValorEstimado() { return valorEstimado; }
    public boolean getTermoDeRiscoAceito() { return termoDeRiscoAceito; }
    public Cliente getCodigoDoCliente() { return codigoDoCliente; }
    public Equipamento getCodigoDoEquipamento() { return codigoDoEquipamento; }
    public List<ServicoOS> getServicos() { return servicos; }
    public List<PecaOS> getPecas() { return pecas; }
    
    public void setNumeroOS(int numeroOS) { this.numeroOS = numeroOS; }
    public void setDataDeAbertura(LocalDate dataDeAbertura) { this.dataDeAbertura = dataDeAbertura; }
    public void setDataDePrevisao(LocalDate dataDePrevisao) { this.dataDePrevisao = dataDePrevisao; }
    public void setDataDeConclusao(LocalDate dataDeConclusao) { this.dataDeConclusao = dataDeConclusao; }
    public void setAvariasNaEntrada(String avariasNaEntrada) { this.avariasNaEntrada = avariasNaEntrada; }
    public void setItensRecebidos(String itensRecebidos) { this.itensRecebidos = itensRecebidos; }
    public void setStatus(String status) { this.status = status; }
    public void setDescricaoDoProblema(String descricaoDoProblema) { this.descricaoDoProblema = descricaoDoProblema; }
    public void setValorEstimado(double valorEstimado) { this.valorEstimado = valorEstimado; }
    public void setTermoDeRiscoAceito(boolean termoDeRiscoAceito) { this.termoDeRiscoAceito = termoDeRiscoAceito; }
    public void setCodigoDoCliente(Cliente codigoDoCliente) { this.codigoDoCliente = codigoDoCliente; }
    public void setCodigoDoEquipamento(Equipamento codigoDoEquipamento) { this.codigoDoEquipamento = codigoDoEquipamento; }
    public void setServicos(List<ServicoOS> servicos) { this.servicos = servicos; }
    public void setPecas(List<PecaOS> pecas) { this.pecas = pecas; }
    
    public boolean isAberta() { return status.equals(ABERTA); }
    public boolean isEm_Andamento() { return status.equals(EM_ANDAMENTO); }
    public boolean isConcluida() { return status.equals(CONCLUIDA); }
    
    public String getNumeroFormatado() {
        return String.format("#%05d", numeroOS);
    }
    
    public double getTotalServicos() {
        double total = 0;
        
        for(ServicoOS servico : servicos) {
            total += servico.getCodigoDoServico().getValorServico();
        }
        
        return total;
    }
    
    public double getTotalPecas() {
        double total = 0;
        
        for(PecaOS peca : pecas) {
            total += peca.getSubtotal();
        }
        
        return total;
    }
    
    public double calcularTotal() {
        return getTotalServicos() + getTotalPecas();
    }
    
}
