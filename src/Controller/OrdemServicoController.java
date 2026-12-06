package Controller;

import Model.Cliente;
import Model.Equipamento;
import Model.OrdemServico;
import Model.PecaOS;
import Model.Pecas;
import Model.ServicoOS;
import Model.Servicos;
import Model.Tecnico;
import Persistence.IClienteCRUD;
import Persistence.IOrdemServicoCRUD;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OrdemServicoController {

    public static final String TERMO_DE_RISCO
            = "TERMO DE RISCO DE MANIPULAÇÃO E CIÊNCIA DO CLIENTE\n\n"
            + "1. Condições de entrada e avarias pré-existentes: O cliente declara que conferiu e "
            + "concorda com o registro das condições físicas e avarias pré-existentes descritas nesta "
            + "Ordem de Serviço, reconhecendo que a assistência técnica não se responsabiliza por "
            + "danos físicos, desgastes ou defeitos anteriores à entrega do equipamento.\n\n"
            + "2. Itens e acessórios recebidos: A assistência técnica responsabiliza-se exclusivamente "
            + "pelo aparelho e pelos acessórios expressamente listados na seção Itens recebidos desta "
            + "Ordem de Serviço. Itens não registrados no ato da entrada não poderão ser reclamados "
            + "posteriormente.\n\n"
            + "3. Riscos inerentes à manipulação técnica: O cliente está ciente de que procedimentos de "
            + "diagnóstico, abertura, limpeza, substituição de componentes ou reparo em equipamentos "
            + "com defeito prévio, sinais de queda, aquecimento ou oxidação envolvem riscos técnicos "
            + "inerentes, podendo agravar falhas ocultas já existentes ou ocasionar a paralisação "
            + "definitiva do aparelho.\n\n"
            + "4. Backup e integridade de dados: A assistência técnica não se responsabiliza pela perda "
            + "total ou parcial de arquivos, fotos, sistemas ou quaisquer dados armazenados no "
            + "equipamento durante o diagnóstico ou reparo. Recomenda-se a realização de backup prévio.\n\n"
            + "5. Orçamento e ciência: Os valores registrados têm caráter estimado e informativo, "
            + "sujeitos a ajuste mediante comunicação prévia caso novos defeitos sejam identificados. "
            + "Ao confirmar o aceite no atendimento, o cliente declara ter lido e concordado "
            + "integralmente com estas condições.";

    private final IOrdemServicoCRUD crud;
    private final IClienteCRUD crudClientes;

    public OrdemServicoController(IOrdemServicoCRUD crud, IClienteCRUD crudClientes) {
        this.crud = crud;
        this.crudClientes = crudClientes;
    }

    public OrdemServico abrir(Cliente cliente, Equipamento equipamento, String relato, String avarias,
            String itens, String previsaoTexto) throws Exception {
        Validador.selecionado(cliente, "Selecione o cliente.");
        Validador.selecionado(equipamento, "Selecione o equipamento.");

        Validador.obrigatorio(relato, "Registre o relato do cliente.");
        Validador.obrigatorio(avarias, "Registre as avarias na entrada.");
        Validador.obrigatorio(itens, "Registre os itens recebidos.");

        LocalDate previsao = null;
        if (previsaoTexto != null && !previsaoTexto.trim().isEmpty()) {
            previsao = Validador.lerData(previsaoTexto, "previsao de conclusão");

            if (previsao.isBefore(LocalDate.now())) {
                throw new IllegalArgumentException("A previsão não pode ser anterior à data de abertura.");
            }
        }

        OrdemServico os = new OrdemServico(0, cliente, equipamento, relato.trim(), avarias.trim(),
                itens.trim(), previsao, true);

        crud.incluir(os);
        return os;
    }

    public void alterarRelato(OrdemServico os, String novoRelato) throws Exception {
        exigirAberta(os);

        os.setDescricaoDoProblema(Validador.obrigatorio(novoRelato, "Informe o relato do cliente."));

        crud.alterarRelato(os);
    }

    public void adicionarServico(OrdemServico os, Servicos servico, Tecnico tecnico) throws Exception {
        exigirAberta(os);

        Validador.selecionado(servico, "Selecione o serviço realizado ou que será realizado.");
        Validador.selecionado(tecnico, "Selecione quem realizou/realizará o serviço.");

        for (ServicoOS servicos : os.getServicos()) {
            if (servicos.getServico().getCodigoDoServico() == servico.getCodigoDoServico()
                    && servicos.getTecnico().getCodigoDoTecnico() == tecnico.getCodigoDoTecnico()) {
                throw new IllegalArgumentException("Este serviço já foi lançado para este ténico nessa OS.");
            }
        }

        ServicoOS item = new ServicoOS(servico, tecnico, servico.getValorServico());

        crud.incluirServico(os.getNumeroOS(), item);

        os.getServicos().add(item);
        atualizarTotal(os);
    }

    public void removerServico(OrdemServico os, ServicoOS servico) throws Exception {
        exigirAberta(os);

        Validador.selecionado(servico, "Selecione o item que deseja remover.");

        crud.excluirServico(os.getNumeroOS(), servico);

        os.getServicos().remove(servico);
        atualizarTotal(os);
    }

    public void adicionarPeca(OrdemServico os, Pecas peca, String quantidadeTexto) throws Exception {
        exigirAberta(os);

        Validador.selecionado(peca, "Selecione a peca do catálogo.");

        int quantidade;
        try {
            quantidade = Integer.parseInt(Validador.obrigatorio(quantidadeTexto, "Informe a quantidade."));
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("Quantidade inválida: use um número inteiro.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        for (PecaOS pecas : os.getPecas()) {
            if (pecas.getPeca().getCodigoDaPeca() == peca.getCodigoDaPeca()) {
                pecas.setQuantidade(pecas.getQuantidade() + quantidade);

                crud.alterarQuantidadePeca(os.getNumeroOS(), pecas);

                atualizarTotal(os);
                return;
            }
        }

        PecaOS novo = new PecaOS(peca, quantidade, peca.getValorUnitario());

        crud.incluirPeca(os.getNumeroOS(), novo);
        os.getPecas().add(novo);
        atualizarTotal(os);
    }

    public void removerPeca(OrdemServico os, PecaOS peca) throws Exception {
        exigirAberta(os);

        Validador.selecionado(peca, "Selecione o item que deseja remover.");

        crud.excluirPeca(os.getNumeroOS(), peca);

        os.getPecas().remove(peca);
        atualizarTotal(os);
    }

    public void aprovarOrcamento(OrdemServico os, boolean termoAceito) throws Exception {
        exigirStatus(os, OrdemServico.ORCAMENTO, "Só é possível aprovar uma OS que está em Orçamento.");

        if (!termoAceito) {
            throw new IllegalArgumentException("Registre o aceite do termo de risco para aprovar o orçamento.");
        }

        gravarMudanca(os, OrdemServico.ABERTA, true, null);
    }

    public void iniciarExecucao(OrdemServico os) throws Exception {
        exigirStatus(os, OrdemServico.ABERTA, "Só é possível iniciar uma OS que está Aberta.");

        gravarMudanca(os, OrdemServico.EM_ANDAMENTO, os.getTermoDeRiscoAceito(), null);
    }

    public void concluir(OrdemServico os) throws Exception {
        exigirStatus(os, OrdemServico.EM_ANDAMENTO, "Só é possível concluir uma OS que está Em andamento.");

        exigirTermoAceito(os);

        gravarMudanca(os, OrdemServico.CONCLUIDA, os.getTermoDeRiscoAceito(), LocalDate.now());
    }

    public void alterarStatus(OrdemServico os, String novoStatus) throws Exception {
        if (os == null) {
            throw new IllegalArgumentException("Nenhuma ordem de serviço selecionada.");
        }
        if (novoStatus == null || novoStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Selecione um status válido.");
        }

        LocalDate dataConclusao;
        if (novoStatus.equals(OrdemServico.CONCLUIDA)) {
            dataConclusao = LocalDate.now();
        } else {
            dataConclusao = null;
        }

        gravarMudanca(os, novoStatus, os.getTermoDeRiscoAceito(), dataConclusao);
    }

    public void gerarPdfOS(OrdemServico os, String caminhoSaida) throws Exception {
        if (os == null) {
            throw new IllegalArgumentException("Ordem de Serviço inválida.");
        }

        if (caminhoSaida == null || caminhoSaida.trim().isEmpty()) {
            throw new IllegalArgumentException("Caminho do arquivo inválido.");
        }

        Util.GeradorPDF.preencherPDF(os, caminhoSaida);
    }

    public OrdemServico consultar(int numeroOS) throws Exception {
        return crud.consultar(numeroOS);
    }

    public List<OrdemServico> buscar(String termo, String status) throws Exception {
        List<OrdemServico> todas = crud.listagemDeOrdens();
        List<OrdemServico> doTermo = new ArrayList<>();

        if (termo == null || termo.trim().isEmpty()) {
            doTermo = todas;
        } else {
            List<Cliente> clientes = crudClientes.buscar(termo.trim(), Validador.somenteLetrasEDigitos(termo), Validador.somenteDigitos(termo));

            for (OrdemServico os : todas) {
                for (Cliente cliente : clientes) {
                    if (os.getCliente().getCodigoDoCliente() == cliente.getCodigoDoCliente()) {
                        doTermo.add(os);
                        break;
                    }
                }
            }
        }

        if (status == null || status.trim().isEmpty() || status.startsWith("Todos")) {
            return doTermo;
        }

        List<OrdemServico> filtradas = new ArrayList<>();

        for (OrdemServico os : doTermo) {
            if (os.getStatus().equals(status)) {
                filtradas.add(os);
            }
        }

        return filtradas;
    }

    public List<OrdemServico> historicoDoCliente(Cliente cliente) throws Exception {
        Validador.selecionado(cliente, "Selecione um cliente");

        List<OrdemServico> historico = new ArrayList<>();
        for (OrdemServico os : crud.listagemDeOrdens()) {
            if (os.getCliente().getCodigoDoCliente() == cliente.getCodigoDoCliente()) {
                historico.add(os);
            }
        }

        return historico;
    }

    public List<Equipamento> equipamentoDoCliente(Cliente cliente) throws Exception {
        List<Equipamento> equipamentos = new ArrayList<>();
        Set<Integer> codigosJaVistos = new HashSet<>();

        for (OrdemServico os : historicoDoCliente(cliente)) {
            if (codigosJaVistos.add(os.getEquipamento().getCodigoDoEquipamento())) {
                equipamentos.add(os.getEquipamento());
            }
        }

        return equipamentos;
    }

    public List<OrdemServico> recentes(int quantidade) throws Exception {
        List<OrdemServico> todas = crud.listagemDeOrdens();
        List<OrdemServico> recentes = new ArrayList<>();

        for (int i = 0; i < todas.size() && i < quantidade; i++) {
            recentes.add(todas.get(i));
        }

        return recentes;
    }

    public int[] resumo() throws Exception {
        int[] contagem = new int[5];

        List<OrdemServico> todas = crud.listagemDeOrdens();
        contagem[0] = todas.size();

        for (OrdemServico os : todas) {
            if (os.getStatus().equals(OrdemServico.ORCAMENTO)) {
                contagem[1]++;
            } else if (os.getStatus().equals(OrdemServico.ABERTA)) {
                contagem[2]++;
            } else if (os.getStatus().equals(OrdemServico.EM_ANDAMENTO)) {
                contagem[3]++;
            } else {
                contagem[4]++;
            }
        }

        return contagem;
    }

    public void exigirTermoAceito(OrdemServico os) {
        if (!os.getTermoDeRiscoAceito()) {
            throw new IllegalArgumentException("O cliente precisa aceitar o Termo de Risco.");
        }
    }

    private void exigirAberta(OrdemServico os) {
        if (os == null) {
            throw new IllegalArgumentException("Nenhuma ordem de serviço selecionada.");
        }

        if (os.isConcluida()) {
            throw new IllegalArgumentException("Uma OS concluida não pode mais ser alterada.");
        }
    }

    private void exigirStatus(OrdemServico os, String statusEsperado, String mensagem) {
        if (os == null) {
            throw new IllegalArgumentException("Nenhuma ordem de serviço selecionada.");
        }

        if (!os.getStatus().equals(statusEsperado)) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    private void gravarMudanca(OrdemServico os, String novoStatus, boolean termoAceito, LocalDate conclusao) throws Exception {
        String statusAnterior = os.getStatus();
        boolean termoAnterior = os.getTermoDeRiscoAceito();
        LocalDate conclusaoAnterior = os.getDataDeConclusao();

        os.setStatus(novoStatus);
        os.setTermoDeRiscoAceito(termoAceito);
        os.setDataDeConclusao(conclusao);

        try {
            crud.alterarStatus(os);
        } catch (Exception erro) {
            os.setStatus(statusAnterior);
            os.setTermoDeRiscoAceito(termoAnterior);
            os.setDataDeConclusao(conclusaoAnterior);
            throw erro;
        }
    }

    private void atualizarTotal(OrdemServico os) throws Exception {
        os.setValorEstimado(os.calcularTotal());

        crud.alterarValor(os);
    }
}
