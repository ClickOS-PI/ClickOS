package Util;

import Model.Cliente;
import Model.Equipamento;
import Model.OrdemServico;
import Model.PecaOS;
import Model.PessoaFisica;
import Model.ServicoOS;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import org.openpdf.text.pdf.AcroFields;
import org.openpdf.text.pdf.PdfReader;
import org.openpdf.text.pdf.PdfStamper;

public class GeradorPDF {

    public static void preencherPDF(OrdemServico os, String caminhoSaida) throws Exception {
        String caminhoModelo = "requisitos/MODELO_PDF.pdf";

        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        DecimalFormat formatoValorSemRS = new DecimalFormat("#,##0.00");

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

        String textoServicos = "";
        String textoValorServicos = "";
        String tecnicoPrincipal = "--";
        if (os.getServicos() != null) {
            for (ServicoOS servico : os.getServicos()) {
                String nomeServico = servico.getServico().getDescricaoDoServico();
                String nomeTecnico = "--";
                if (servico.getTecnico() != null) {
                    nomeTecnico = servico.getTecnico().getNomeCompleto();

                    if (tecnicoPrincipal.equals("--")) {
                        tecnicoPrincipal = nomeTecnico;
                    }
                }
                String valor = formatoValorSemRS.format(servico.getValorServico());

                textoServicos += "- " + nomeServico + "\nTécnico Executor: " + nomeTecnico + "\n";
                textoValorServicos += valor + "\n";

                valorTotal += servico.getValorServico();
            }
        }
        campos.setFieldProperty("SERVICO_OS", "textsize", 8.5f, null);
        campos.setFieldProperty("VALOR_SERVICO_PRATICADO", "textsize", 8.5f, null);
        campos.setFieldProperty("PECA_OS", "textsize", 8.5f, null);
        campos.setFieldProperty("VALOR_SUBTOTAL", "textsize", 8.5f, null);

        if (os.getServicos() != null) {
            for (ServicoOS servico : os.getServicos()) {
                String nomeServico = servico.getServico().getDescricaoDoServico();
                String nomeTecnico = "--";
                if (servico.getTecnico() != null) {
                    nomeTecnico = servico.getTecnico().getNomeCompleto();
                }
                String valor = formatoValorSemRS.format(servico.getValorServico());

                if (!textoServicos.isEmpty()) {
                    textoServicos += "\n";
                    textoValorServicos += "\n";
                }

                textoServicos += "- " + nomeServico + " (Téc.: " + nomeTecnico + ")";
                textoValorServicos += valor;

                valorTotal += servico.getValorServico();
            }
        }
        campos.setField("SERVICO_OS", textoServicos);
        campos.setField("VALOR_SERVICO_PRATICADO", textoValorServicos);
        campos.setField("TECNICO_RESPONSAVEL", "");

        String textoPecas = "";
        String textoValorPecas = "";
        if (os.getPecas() != null) {
            for (PecaOS peca : os.getPecas()) {
                String nomePeca = peca.getPeca().getNomeDaPeca();
                int quantidade = peca.getQuantidade();
                String valorUnitarioPraticado = formatoMoeda.format(peca.getValorUnitarioPraticado());
                String subtotal = formatoValorSemRS.format(peca.getSubtotal());

                if (!textoPecas.isEmpty()) {
                    textoPecas += "\n";
                    textoValorPecas += "\n";
                }

                textoPecas += "- " + nomePeca + " (" + quantidade + "x " + valorUnitarioPraticado + ")";
                textoValorPecas += subtotal;

                valorTotal += peca.getSubtotal();
            }
        }
        campos.setField("PECA_OS", textoPecas);
        campos.setField("VALOR_SUBTOTAL", textoValorPecas);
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
