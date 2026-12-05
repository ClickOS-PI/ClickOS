package View;

import Controller.OrdemServicoController;
import Model.OrdemServico;
import Persistence.ClienteDAO;
import Persistence.EquipamentoDAO;
import Persistence.OrdemServicoDAO;
import java.awt.Container;
import java.io.File;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;

public class registroLocalizadoHistorico extends javax.swing.JPanel {

    private OrdemServico osAtual;
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
    private final OrdemServicoController osController = new OrdemServicoController(
            new OrdemServicoDAO(clienteDAO, equipamentoDAO),
            clienteDAO
    );

    public registroLocalizadoHistorico() {
        initComponents();
        buttonGroup1.clearSelection();
        
        bntVoltarParaOrdensDeServico.addActionListener(evt -> navegarPara(new ordemServico()));
    }

    public registroLocalizadoHistorico(OrdemServico os) {
        this.osAtual = os;
        
        initComponents();
        buttonGroup1.clearSelection();
        
        bntVoltarParaOrdensDeServico.addActionListener(evt -> navegarPara(new ordemServico()));
        carregarDadosOS();
    }

    private void carregarDadosOS() {
        if (osAtual == null) {
            return;
        }

        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        lblCodigoOS.setText(osAtual.getNumeroFormatado());
        lblCodigoOS2.setText(osAtual.getNumeroFormatado());

        if (osAtual.getCliente() != null) {
            txtCliente.setText(osAtual.getCliente().getNomeExibicao());
        } else {
            txtCliente.setText("--");
        }

        if (osAtual.getEquipamento() != null) {
            txtEquipamento.setText(osAtual.getEquipamento().toString());
        } else {
            txtEquipamento.setText("--");
        }

        if (osAtual.getDataDeAbertura() != null) {
            txtAbertura.setText(osAtual.getDataDeAbertura().format(formatoData));
        } else {
            txtAbertura.setText("--");
        }

        txtValorEstimado.setText(formatoMoeda.format(osAtual.getValorEstimado()));

        if (osAtual.getDescricaoDoProblema() != null) {
            txtProblemaRelatado.setText(osAtual.getDescricaoDoProblema());
        } else {
            txtProblemaRelatado.setText("--");
        }

        lblStatusOS.setText(osAtual.getStatus());

        if (osAtual.getTermoDeRiscoAceito()) {
            lblTermoDeRisco.setText("Termo de risco aceito");
        } else {
            lblTermoDeRisco.setText("Termo de risco não aceito");
        }

        if (osAtual.getAvariasNaEntrada() != null) {
            txtAvarias.setText(osAtual.getAvariasNaEntrada());
        } else {
            txtAvarias.setText("--");
        }

        if (osAtual.getItensRecebidos() != null) {
            txtItensRecebidos.setText(osAtual.getItensRecebidos());
        } else {
            txtItensRecebidos.setText("--");
        }
    }

    private void tentarGerarPDF() {
        if (osAtual == null) {
            JOptionPane.showMessageDialog(this, "Nenhuma OS carregada para gerar PDF.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Salvar comprovante da OS");
        chooser.setFileFilter(new FileNameExtensionFilter("Arquivo PDF (*.pdf)", "pdf"));
        chooser.setSelectedFile(new File("OS_" + osAtual.getNumeroOS() + ".pdf"));

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            String caminho = chooser.getSelectedFile().getAbsolutePath();
            if (!caminho.toLowerCase().endsWith(".pdf")) {
                caminho += ".pdf";
            }
            try {
                osController.gerarPdfOS(osAtual, caminho);
                JOptionPane.showMessageDialog(this, "PDF salvo com sucesso em:\n" + caminho);
            } catch (Exception ex) {
                boolean tentarNovamente = salvarPdf.mostrarErro(this, osAtual);
                if (tentarNovamente) {
                    tentarGerarPDF();
                }
            }
        }
    }

    private void navegarPara(JPanel novaTela) {
        Container pai = SwingUtilities.getAncestorOfClass(menuInterativo.class, this);
        if (pai instanceof menuInterativo) {
            ((menuInterativo) pai).mostrarTela(novaTela);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblDadoAtendimento = new javax.swing.JLabel();
        lblCliente = new javax.swing.JLabel();
        txtCliente = new javax.swing.JLabel();
        lblEquipamento = new javax.swing.JLabel();
        txtEquipamento = new javax.swing.JLabel();
        lblAbertura = new javax.swing.JLabel();
        txtAbertura = new javax.swing.JLabel();
        lblValorEstimado = new javax.swing.JLabel();
        txtValorEstimado = new javax.swing.JLabel();
        lblProblemaRelatado = new javax.swing.JLabel();
        txtProblemaRelatado = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        lblCodigoOS = new javax.swing.JLabel();
        lblOrdensServico_OS = new javax.swing.JLabel();
        lblOrdensServico_OS2 = new javax.swing.JLabel();
        lblCodigoOS2 = new javax.swing.JLabel();
        bntServicosEPecasDaOS = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        lblStatusComprovante = new javax.swing.JLabel();
        lblStatusOS = new javax.swing.JLabel();
        bntGerarPDFdaOS = new javax.swing.JButton();
        lblTermoDeRisco = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lblCondicoesRegistradasNaEntrada = new javax.swing.JLabel();
        lblAvarias = new javax.swing.JLabel();
        lblItensRecebidos = new javax.swing.JLabel();
        txtItensRecebidos = new javax.swing.JLabel();
        txtAvarias = new javax.swing.JLabel();
        bntVoltarParaOrdensDeServico = new javax.swing.JButton();

        setToolTipText("Registro da OS");

        jPanel1.setToolTipText("Painel de Atendimento");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblDadoAtendimento.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblDadoAtendimento.setForeground(new java.awt.Color(66, 72, 79));
        lblDadoAtendimento.setText("Dados do atendimento");

        lblCliente.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblCliente.setForeground(new java.awt.Color(66, 72, 79));
        lblCliente.setText("Cliente");

        txtCliente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblEquipamento.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblEquipamento.setForeground(new java.awt.Color(66, 72, 79));
        lblEquipamento.setText("Equipamento");

        txtEquipamento.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblAbertura.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblAbertura.setForeground(new java.awt.Color(66, 72, 79));
        lblAbertura.setText("Abertura");

        txtAbertura.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblValorEstimado.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblValorEstimado.setForeground(new java.awt.Color(66, 72, 79));
        lblValorEstimado.setText("Valor estimado");

        txtValorEstimado.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblProblemaRelatado.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblProblemaRelatado.setForeground(new java.awt.Color(66, 72, 79));
        lblProblemaRelatado.setText("Problema relatado");

        txtProblemaRelatado.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtProblemaRelatado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblProblemaRelatado)
                            .addComponent(lblDadoAtendimento)
                            .addComponent(lblCliente)
                            .addComponent(lblAbertura)
                            .addComponent(txtCliente, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
                            .addComponent(txtAbertura, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 52, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblEquipamento)
                            .addComponent(txtEquipamento, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
                            .addComponent(lblValorEstimado)
                            .addComponent(txtValorEstimado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(26, 26, 26))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblDadoAtendimento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCliente)
                    .addComponent(lblEquipamento))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblAbertura)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtAbertura, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblProblemaRelatado))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(txtEquipamento, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblValorEstimado)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtValorEstimado, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtProblemaRelatado, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(42, Short.MAX_VALUE))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblCodigoOS.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblCodigoOS.setForeground(new java.awt.Color(66, 72, 79));
        lblCodigoOS.setText("AQUI SERÁ O NUMERO DA OS");

        lblOrdensServico_OS.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblOrdensServico_OS.setForeground(new java.awt.Color(66, 72, 79));
        lblOrdensServico_OS.setText("Ordens de serviço  /  OS");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(205, 205, 205)
                .addComponent(lblCodigoOS)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel8Layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(lblOrdensServico_OS)
                    .addContainerGap(1166, Short.MAX_VALUE)))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addComponent(lblCodigoOS)
                .addContainerGap())
            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                    .addContainerGap(24, Short.MAX_VALUE)
                    .addComponent(lblOrdensServico_OS)
                    .addContainerGap()))
        );

        lblOrdensServico_OS2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblOrdensServico_OS2.setForeground(new java.awt.Color(5, 28, 73));
        lblOrdensServico_OS2.setText("Ordem de serviço");

        lblCodigoOS2.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblCodigoOS2.setForeground(new java.awt.Color(66, 72, 79));
        lblCodigoOS2.setText("AQUI SERÁ O NUMERO DA OS");

        bntServicosEPecasDaOS.setBackground(new java.awt.Color(5, 28, 73));
        bntServicosEPecasDaOS.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntServicosEPecasDaOS.setForeground(new java.awt.Color(255, 255, 255));
        bntServicosEPecasDaOS.setText("Serviços e peças da OS");
        bntServicosEPecasDaOS.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bntServicosEPecasDaOS.addActionListener(this::bntServicosEPecasDaOSActionPerformed);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel4.setForeground(new java.awt.Color(66, 72, 79));

        lblStatusComprovante.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblStatusComprovante.setForeground(new java.awt.Color(66, 72, 79));
        lblStatusComprovante.setText("Status e comprovante");

        lblStatusOS.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblStatusOS.setForeground(new java.awt.Color(0, 153, 0));
        lblStatusOS.setText("aqui mostra o status da OS ");

        bntGerarPDFdaOS.setBackground(new java.awt.Color(5, 28, 73));
        bntGerarPDFdaOS.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        bntGerarPDFdaOS.setForeground(new java.awt.Color(255, 255, 255));
        bntGerarPDFdaOS.setText("Gerar PDF da OS");
        bntGerarPDFdaOS.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bntGerarPDFdaOS.addActionListener(this::bntGerarPDFdaOSActionPerformed);

        lblTermoDeRisco.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblTermoDeRisco.setForeground(new java.awt.Color(0, 153, 0));
        lblTermoDeRisco.setText("Termo de risco aceito");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblStatusComprovante)
                    .addComponent(lblStatusOS)
                    .addComponent(bntGerarPDFdaOS, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTermoDeRisco, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblStatusComprovante)
                .addGap(0, 0, 0)
                .addComponent(lblStatusOS, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(bntGerarPDFdaOS, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTermoDeRisco)
                .addGap(40, 40, 40))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel5.setForeground(new java.awt.Color(66, 72, 79));

        lblCondicoesRegistradasNaEntrada.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblCondicoesRegistradasNaEntrada.setForeground(new java.awt.Color(66, 72, 79));
        lblCondicoesRegistradasNaEntrada.setText("Condições registradas na entrada");

        lblAvarias.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblAvarias.setForeground(new java.awt.Color(66, 72, 79));
        lblAvarias.setText("Avarias:");

        lblItensRecebidos.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblItensRecebidos.setForeground(new java.awt.Color(66, 72, 79));
        lblItensRecebidos.setText("Itens recebidos:");

        txtItensRecebidos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtAvarias.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(lblAvarias)
                        .addGap(564, 564, 564)
                        .addComponent(lblItensRecebidos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtItensRecebidos, javax.swing.GroupLayout.PREFERRED_SIZE, 552, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblCondicoesRegistradasNaEntrada))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel5Layout.createSequentialGroup()
                    .addGap(81, 81, 81)
                    .addComponent(txtAvarias, javax.swing.GroupLayout.PREFERRED_SIZE, 538, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(695, Short.MAX_VALUE)))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblCondicoesRegistradasNaEntrada)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblItensRecebidos)
                    .addComponent(lblAvarias))
                .addGap(37, 37, 37))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtItensRecebidos, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel5Layout.createSequentialGroup()
                    .addGap(40, 40, 40)
                    .addComponent(txtAvarias, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)))
        );

        bntVoltarParaOrdensDeServico.setBackground(new java.awt.Color(255, 255, 255));
        bntVoltarParaOrdensDeServico.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntVoltarParaOrdensDeServico.setForeground(new java.awt.Color(66, 72, 79));
        bntVoltarParaOrdensDeServico.setText("Voltar para ordens de serviço");
        bntVoltarParaOrdensDeServico.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(lblOrdensServico_OS2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblCodigoOS2)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(bntVoltarParaOrdensDeServico, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(bntServicosEPecasDaOS, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(46, 46, 46)
                                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(32, 32, 32)))))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOrdensServico_OS2)
                    .addComponent(lblCodigoOS2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bntServicosEPecasDaOS, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bntVoltarParaOrdensDeServico, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(724, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1370, 1370));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void bntServicosEPecasDaOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntServicosEPecasDaOSActionPerformed
        navegarPara(new servicoRealizado(osAtual));
    }//GEN-LAST:event_bntServicosEPecasDaOSActionPerformed

    private void bntGerarPDFdaOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntGerarPDFdaOSActionPerformed
        tentarGerarPDF();
    }//GEN-LAST:event_bntGerarPDFdaOSActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bntGerarPDFdaOS;
    private javax.swing.JButton bntServicosEPecasDaOS;
    private javax.swing.JButton bntVoltarParaOrdensDeServico;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lblAbertura;
    private javax.swing.JLabel lblAvarias;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblCodigoOS;
    private javax.swing.JLabel lblCodigoOS2;
    private javax.swing.JLabel lblCondicoesRegistradasNaEntrada;
    private javax.swing.JLabel lblDadoAtendimento;
    private javax.swing.JLabel lblEquipamento;
    private javax.swing.JLabel lblItensRecebidos;
    private javax.swing.JLabel lblOrdensServico_OS;
    private javax.swing.JLabel lblOrdensServico_OS2;
    private javax.swing.JLabel lblProblemaRelatado;
    private javax.swing.JLabel lblStatusComprovante;
    private javax.swing.JLabel lblStatusOS;
    private javax.swing.JLabel lblTermoDeRisco;
    private javax.swing.JLabel lblValorEstimado;
    private javax.swing.JLabel txtAbertura;
    private javax.swing.JLabel txtAvarias;
    private javax.swing.JLabel txtCliente;
    private javax.swing.JLabel txtEquipamento;
    private javax.swing.JLabel txtItensRecebidos;
    private javax.swing.JLabel txtProblemaRelatado;
    private javax.swing.JLabel txtValorEstimado;
    // End of variables declaration//GEN-END:variables
}
