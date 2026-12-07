package Util;

import Model.Cliente;
import Model.Equipamento;
import Model.OrdemServico;
import Model.PecaOS;
import Model.PessoaFisica;
import Model.ServicoOS;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import org.openpdf.text.pdf.AcroFields;
import org.openpdf.text.pdf.PdfReader;
import org.openpdf.text.pdf.PdfStamper;

public class GeradorPDF {

    private static final int MAX_SERVICOS = 17;
    private static final int MAX_PECAS = 17;

    public static void preencherPDF(OrdemServico os, String caminhoSaida) throws Exception {
        String caminhoModelo = "requisitos/MODELO_PDF.pdf";

        Locale ptBR = Locale.forLanguageTag("pt-BR");
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(ptBR);
        DecimalFormat formatoValorSemRS = new DecimalFormat("#,##0.00", DecimalFormatSymbols.getInstance(ptBR));

        List<ServicoOS> servicos = os.getServicos();
        List<PecaOS> pecas = os.getPecas();

        if (servicos != null && servicos.size() > MAX_SERVICOS) {
            throw new IllegalArgumentException("O comprovante comporta no máximo " + MAX_SERVICOS
                    + " serviços, mas a OS tem " + servicos.size() + ".");
        }
        if (pecas != null && pecas.size() > MAX_PECAS) {
            throw new IllegalArgumentException("O comprovante comporta no máximo " + MAX_PECAS
                    + " peças, mas a OS tem " + pecas.size() + ".");
        }

        PdfReader reader = new PdfReader(caminhoModelo);
        PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(caminhoSaida));
        AcroFields campos = stamper.getAcroFields();

        String numeroSemHash;
        if (os.getNumeroFormatado() != null) {
            numeroSemHash = os.getNumeroFormatado().replace("#", "").trim();
        } else {
            numeroSemHash = String.valueOf(os.getNumeroOS());
        }

        campos.setField("NUMERO_OS", numeroSemHash);
        campos.setField("STATUS", os.getStatus());

        if (os.getDataDeAbertura() != null) {
            campos.setField("DATA_ABERTURA", os.getDataDeAbertura().format(formatoData));
        } else {
            campos.setField("DATA_ABERTURA", "--");
        }

        if (os.getDataDePrevisao() != null) {
            campos.setField("DATA_PREVISTA", os.getDataDePrevisao().format(formatoData));
        } else {
            campos.setField("DATA_PREVISTA", "--");
        }

        if (os.getDataDeConclusao() != null) {
            campos.setField("DATA_CONCLUSAO", os.getDataDeConclusao().format(formatoData));
        } else {
            campos.setField("DATA_CONCLUSAO", "--");
        }

        Cliente cliente = os.getCliente();
        if (cliente != null) {
            String telefone = cliente.getTelefoneFormatado(cliente.getTelefone_DDD(), cliente.getTelefone_Numero());
            campos.setField("NOME_EXIBICAO", cliente.getNomeExibicao());
            if (cliente instanceof PessoaFisica) {
                campos.setField("DOCUMENTO_IDENTIFICACAO", "CPF: " + cliente.getDocumento());
            } else {
                campos.setField("DOCUMENTO_IDENTIFICACAO", "CNPJ: " + cliente.getDocumento());
            }
            campos.setField("TELEFONE", telefone);
        }

        Equipamento equipamento = os.getEquipamento();
        if (equipamento != null) {
            campos.setField("EQUIPAMENTO", equipamento.getTipo() + " " + equipamento.getMarca() + " " + equipamento.getModelo());
            if (equipamento.getNumeroDeSerie() != null && !equipamento.getNumeroDeSerie().trim().isEmpty()) {
                campos.setField("NUMERO_SERIE", equipamento.getNumeroDeSerie());
            } else {
                campos.setField("NUMERO_SERIE", "--");
            }
        }

        if (os.getDescricaoDoProblema() != null) {
            campos.setField("RELATO", os.getDescricaoDoProblema());
        } else {
            campos.setField("RELATO", "--");
        }

        if (os.getAvariasNaEntrada() != null) {
            campos.setField("AVARIAS_NA_ENTRADA", os.getAvariasNaEntrada());
        } else {
            campos.setField("AVARIAS_NA_ENTRADA", "--");
        }

        if (os.getItensRecebidos() != null) {
            campos.setField("ITENS_RECEBIDOS", os.getItensRecebidos());
        } else {
            campos.setField("ITENS_RECEBIDOS", "--");
        }

        double valorTotal = 0;

        if (servicos != null) {
            for (int i = 0; i < servicos.size(); i++) {
                ServicoOS servico = servicos.get(i);
                int n = i + 1;

                String nomeServico = servico.getServico().getDescricaoDoServico();
                String nomeTecnico = "--";
                if (servico.getTecnico() != null) {
                    nomeTecnico = servico.getTecnico().getNomeCompleto();
                }

                campos.setField("SERVICO_OS_" + n, nomeServico);
                campos.setField("TECNICO_RESPONSAVEL_" + n, "Técnico: " + nomeTecnico);
                campos.setField("VALOR_SERVICO_PRATICADO_" + n, formatoMoeda.format(servico.getValorServico()));

                valorTotal += servico.getValorServico();
            }
        }

        if (pecas != null) {
            for (int i = 0; i < pecas.size(); i++) {
                PecaOS peca = pecas.get(i);
                int n = i + 1;

                String nomePeca = peca.getPeca().getNomeDaPeca();
                String detalhe = peca.getQuantidade() + " unidade(s) x "
                        + formatoMoeda.format(peca.getValorUnitarioPraticado());

                campos.setField("PECA_OS_" + n, nomePeca);
                campos.setField("DETALHE_PECA_" + n, detalhe);
                campos.setField("VALOR_SUBTOTAL_" + n, formatoMoeda.format(peca.getSubtotal()));

                valorTotal += peca.getSubtotal();
            }
        }

        campos.setField("SUBTOTAL", formatoValorSemRS.format(valorTotal));

        if (os.getTermoDeRiscoAceito()) {
            campos.setField("ACEITE_TEXTO", "Aceite registrado no atendimento.");
        } else {
            campos.setField("ACEITE_TEXTO", "Aceite não foi registrado no atendimento.");
        }

        campos.setField("DATA_ASSINATURA", LocalDate.now().format(formatoData));

        stamper.setFormFlattening(true);
        stamper.close();
        reader.close();
    }
}