package Model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdemServico {
    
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
        this.status = "Orçamento";
    }
}
