package Util;

import Model.Cliente;
import Model.Equipamento;
import Model.OrdemServico;
import Model.PecaOS;
import Model.PessoaFisica;
import Model.ServicoOS;
import java.io.FileOutputStream;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import org.openpdf.text.pdf.AcroFields;
import org.openpdf.text.pdf.PdfReader;
import org.openpdf.text.pdf.PdfStamper;

public class GeradorPDF {

    public static void preencherPDF(OrdemServico os, String caminhoModelo, String caminhoSaida) throws Exception {
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pf", "BR"));

        PdfReader reader = new PdfReader(caminhoModelo);
        PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(caminhoSaida));
        AcroFields campos = stamper.getAcroFields();

        campos.setField("${NUMERO_OS}", os.getNumeroFormatado());
        campos.setField("${STATUS}", os.getStatus());

        if (os.getDataDeAbertura() != null) {
            campos.setField("${DATA_ABERTURA}", os.getDataDeAbertura().format(formatoData));
        } else {
            campos.setField("${DATA_ABERTURA}", "--");
        }

        if (os.getDataDePrevisao() != null) {
            campos.setField("${DATA_PREVISAO}", os.getDataDePrevisao().format(formatoData));
        } else {
            campos.setField("${DATA_PREVISAO}", "--");
        }

        if (os.getDataDeAbertura() != null) {
            campos.setField("${DATA_CONCLUSAO}", os.getDataDeConclusao().format(formatoData));
        } else {
            campos.setField("${DATA_CONCLUSAO}", "--");
        }

        Cliente cliente = os.getCliente();
        if (cliente != null) {
            String telefone = cliente.getTelefoneFormatado((cliente.getTelefone_DDD()), cliente.getTelefone_Numero());
            campos.setField("${NOME_EXIBICAO}", cliente.getNomeExibicao());
            if (cliente instanceof PessoaFisica) {
                campos.setField("${DOCUMENTO_IDENTIFICACAO}", "CPF: " + cliente.getDocumento());
            } else {
                campos.setField("${DOCUMENTO_IDENTIFICACAO}", "CNPJ: " + cliente.getDocumento());
            }
            campos.setField("${TELEFONE}", telefone);
        }

        Equipamento equipamento = os.getEquipamento();
        if (equipamento != null) {
            campos.setField("${EQUIPAMENTO}", equipamento.getTipo() + " " + equipamento.getMarca() + " " + equipamento.getModelo());

            if (equipamento.getNumeroDeSerie() != null || !equipamento.getNumeroDeSerie().trim().isEmpty()) {
                campos.setField("${NUMERO_SERIE}", equipamento.getNumeroDeSerie());
            } else {
                campos.setField("${NUMERO_SERIE}", "--");
            }

            campos.setField("${RELATO}", os.getDescricaoDoProblema());
            campos.setField("${AVARIAS_NA_ENTRADA}", os.getAvariasNaEntrada());
            campos.setField("${ITENS_RECEBIDOS}", os.getItensRecebidos());
            
            double valorTotal = 0;
            
            String textoServicos = "";
            String textoValorServicos = "";
            if (os.getServicos() != null) {
                for (ServicoOS servico : os.getServicos()) {
                    String nomeServico = servico.getServico().getDescricaoDoServico();
                    String valor = formatoMoeda.format(servico.getValorServico());
                    
                    textoServicos = textoServicos + "- " + nomeServico + "\nTecnico Executor: " + nomeServico + "\n";
                    textoValorServicos = textoValorServicos + "R$ " + valor + "\n";
                    
                    valorTotal += servico.getValorServico();
                }
            }
            campos.setField("${SERVICO_OS}", textoServicos);
            campos.setField("${VALOR_SERVICO_PRATICADO}", textoValorServicos);
            
            String textoPecas = "";
            String textoValorPecas = "";
            if (os.getPecas() != null) {
                for (PecaOS peca : os.getPecas()) {
                    String nomePeca = peca.getPeca().getNomeDaPeca();
                    int quantidade = peca.getQuantidade();
                    String valorUnitarioPraticado = formatoMoeda.format(peca.getValorUnitarioPraticado());
                    String subtotal = formatoMoeda.format(peca.getSubtotal());
                    
                    textoPecas = textoPecas + "- " + nomePeca + "\n " + quantidade + "unidade(s) a R$ " + valorUnitarioPraticado + "\n";
                    textoValorPecas = textoValorPecas + "R$ " + subtotal + "\n";
                    
                    valorTotal += peca.getSubtotal();
                }
            }
            campos.setField("${PECA_OS}", textoPecas);
            campos.setField("${VALOR_SUBTOTAL}", textoValorPecas);
            
            String valorTotal_S = formatoMoeda.format(valorTotal);
            campos.setField("${SUBTOTAL}", valorTotal_S);
            
            if (os.getTermoDeRiscoAceito() == true) {
                campos.setField("${ACEITE_TEXTO}", "Aceite registrado no atendimento.");
            } else {
                campos.setField("${ACEITE_TEXTO}", "Aceite não foi registrado no atendimento.");
            }
            
            campos.setField("${DATA_ASSINATURA}", LocalDate.now().format(formatoData));
            
            stamper.setFormFlattening(true);
            
            stamper.close();
            reader.close();
        }
    }
}
