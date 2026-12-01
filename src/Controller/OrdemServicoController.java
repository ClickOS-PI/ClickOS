package Controller;

import Model.Cliente;
import Model.Equipamento;
import Model.OrdemServico;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrdemServicoController {

    private final List<OrdemServico> ordens = new ArrayList<>();
    private int proximoNumero = 1;

    public OrdemServico abrir(Cliente cliente, Equipamento equipamento,
            String problema, String avarias, String itensRecebidos,
            LocalDate previsao, boolean termoAceito) {

        if (cliente == null) {
            throw new IllegalArgumentException("Selecione o cliente.");
        }
        if (equipamento == null) {
            throw new IllegalArgumentException("Selecione o equipamento.");
        }
        if (problema.isBlank()) {
            throw new IllegalArgumentException("Preencha o relato do cliente.");
        }
        if (avarias.isBlank()) {
            throw new IllegalArgumentException("Registre as avarias na entrada.");
        }
        if (itensRecebidos.isBlank()) {
            throw new IllegalArgumentException("Registre os itens recebidos.");
        }
        if (!termoAceito) {
            throw new IllegalArgumentException("Registre o aceite do termo de risco para salvar a OS.");
        }

        OrdemServico os = new OrdemServico(proximoNumero, cliente, equipamento,
                problema.trim(), avarias.trim(), itensRecebidos.trim(), previsao, termoAceito);
        
        os.setNumeroOS(proximoNumero++);
        os.setTermoDeRiscoAceito(termoAceito);
        ordens.add(os);
        return os;
    }

    public void concluir(OrdemServico os) {
        os.setStatus(OrdemServico.CONCLUIDA);
        os.setDataDeConclusao(LocalDate.now());
    }

    public List<OrdemServico> listar() {
        return Collections.unmodifiableList(ordens);
    }

    public List<OrdemServico> doCliente(Cliente cliente) {
        List<OrdemServico> lista = new ArrayList<>();
        for (OrdemServico os : ordens) {
            if (os.getCliente() == cliente) {
                lista.add(os);
            }
        }
        return lista;
    }

//    Nome do cliente da OS mais recente deste equipamento 
    public String solicitanteDo(Equipamento equipamento) {
        for (int i = ordens.size() - 1; i >= 0; i--) {
            if (ordens.get(i).getEquipamento() == equipamento) {
                return ordens.get(i).getCliente().getNomeExibicao();
            }
        }
        return "-";
    }
}
