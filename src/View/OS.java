package View;

import Controller.OrdemServicoController;
import Model.OrdemServico;
import Persistence.ClienteDAO;
import Persistence.EquipamentoDAO;
import Persistence.OrdemServicoDAO;
import java.awt.Container;
import java.awt.Dialog;
import java.awt.Window;
import javax.swing.JDialog;
import java.io.File;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;

public class OS extends javax.swing.JPanel {

    private OrdemServico osAtual;
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
    private final OrdemServicoController osController = new OrdemServicoController(
            new OrdemServicoDAO(clienteDAO, equipamentoDAO),
            clienteDAO
    );

    public OS() {
        initComponents();
        buttonGroup1.clearSelection();
        configurarBotoes();
    }

    public OS(OrdemServico os) {
        this.osAtual = os;

        initComponents();
        buttonGroup1.clearSelection();
        configurarBotoes();
        carregarDadosOS();
    }

    private void configurarBotoes() {
        btnEditarOS.addActionListener(evt -> navegarPara(new editarOs(osAtual)));
        btnVoltarParaOrdensDeServico.addActionListener(evt -> navegarPara(new ordemServico()));
        btnMarcarComoConcluida.addActionListener(evt -> concluirOrdemServico());
    }

    private void carregarDadosOS() {
        if (osAtual == null) {
            return;
        }

        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyy");
        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        lblNumeroDaOS.setText(osAtual.getNumeroFormatado());
        lblNumeroDaOS2.setText(osAtual.getNumeroFormatado());

        if (osAtual.getCliente() != null) {
            txtCliente.setText(osAtual.getCliente().getNomeExibicao());
            txtCliente2.setText(osAtual.getCliente().getNomeExibicao());
        } else {
            txtCliente.setText("--");
            txtCliente2.setText("--");
        }

        if (osAtual.getEquipamento() != null) {
            txtEquipamento.setText(osAtual.getEquipamento().toString());
            txtEquipamento2.setText(osAtual.getEquipamento().toString());
        } else {
            txtEquipamento.setText("--");
            txtEquipamento2.setText("--");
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

        lblStatus.setText(osAtual.getStatus());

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

        btnMarcarComoConcluida.setEnabled(!osAtual.isConcluida());
    }

    private void concluirOrdemServico() {
        if (osAtual == null) {
            JOptionPane.showMessageDialog(this, "Nenhuma OS carregada.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Window janelaPai = SwingUtilities.getWindowAncestor(this);
        concluirOs painelPopup = new concluirOs(osAtual, osController);

        JDialog popup = new JDialog(janelaPai, "Concluir OS", Dialog.ModalityType.APPLICATION_MODAL);
        popup.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        popup.getContentPane().add(painelPopup);
        popup.pack();
        popup.setLocationRelativeTo(janelaPai);
        popup.setResizable(false);
        popup.setVisible(true);

        if (painelPopup.isConcluida()) {
            carregarDadosOS();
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
        lblDadosDoAtendimento = new javax.swing.JLabel();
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
        lblNumeroDaOS = new javax.swing.JLabel();
        lblOrdensDeServico = new javax.swing.JLabel();
        lblOrdensDeServico2 = new javax.swing.JLabel();
        lblNumeroDaOS2 = new javax.swing.JLabel();
        btnEditarOS = new javax.swing.JButton();
        btnSalvarPecasDaOS = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        lblStatusComprovante = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        btnMarcarComoConcluida = new javax.swing.JButton();
        btnGerarPDFdaOS = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        lblCondicoesRegistradasNaEntrada = new javax.swing.JLabel();
        lblAvarias = new javax.swing.JLabel();
        lblItensRecebidos = new javax.swing.JLabel();
        txtItensRecebidos = new javax.swing.JLabel();
        txtAvarias = new javax.swing.JLabel();
        btnVoltarParaOrdensDeServico = new javax.swing.JButton();
        txtCliente2 = new javax.swing.JLabel();
        txtEquipamento2 = new javax.swing.JLabel();

        setToolTipText("OS");

        jPanel1.setToolTipText("Painel de Atendimento");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblDadosDoAtendimento.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblDadosDoAtendimento.setForeground(new java.awt.Color(66, 72, 79));
        lblDadosDoAtendimento.setText("Dados do atendimento");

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
                            .addComponent(lblDadosDoAtendimento)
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
                .addComponent(lblDadosDoAtendimento)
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

        lblNumeroDaOS.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNumeroDaOS.setForeground(new java.awt.Color(66, 72, 79));
        lblNumeroDaOS.setText("AQUI SERÁ O NUMERO DA OS");

        lblOrdensDeServico.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblOrdensDeServico.setForeground(new java.awt.Color(66, 72, 79));
        lblOrdensDeServico.setText("Ordens de serviço  /  OS");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(205, 205, 205)
                .addComponent(lblNumeroDaOS)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel8Layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(lblOrdensDeServico)
                    .addContainerGap(1166, Short.MAX_VALUE)))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addComponent(lblNumeroDaOS)
                .addContainerGap())
            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                    .addContainerGap(24, Short.MAX_VALUE)
                    .addComponent(lblOrdensDeServico)
                    .addContainerGap()))
        );

        lblOrdensDeServico2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblOrdensDeServico2.setForeground(new java.awt.Color(5, 28, 73));
        lblOrdensDeServico2.setText("Ordem de serviço");

        lblNumeroDaOS2.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNumeroDaOS2.setForeground(new java.awt.Color(66, 72, 79));
        lblNumeroDaOS2.setText("AQUI SERÁ O NUMERO DA OS");

        btnEditarOS.setBackground(new java.awt.Color(255, 255, 255));
        btnEditarOS.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnEditarOS.setForeground(new java.awt.Color(66, 72, 79));
        btnEditarOS.setText("Editar OS");
        btnEditarOS.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnSalvarPecasDaOS.setBackground(new java.awt.Color(5, 28, 73));
        btnSalvarPecasDaOS.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSalvarPecasDaOS.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvarPecasDaOS.setText("Serviços e peças da OS");
        btnSalvarPecasDaOS.addActionListener(this::btnSalvarPecasDaOSActionPerformed);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel4.setForeground(new java.awt.Color(66, 72, 79));

        lblStatusComprovante.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblStatusComprovante.setForeground(new java.awt.Color(66, 72, 79));
        lblStatusComprovante.setText("Status e comprovante");

        lblStatus.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblStatus.setForeground(new java.awt.Color(66, 72, 79));
        lblStatus.setText("aqui mostra o status da OS ");

        btnMarcarComoConcluida.setBackground(new java.awt.Color(255, 255, 255));
        btnMarcarComoConcluida.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnMarcarComoConcluida.setForeground(new java.awt.Color(66, 72, 79));
        btnMarcarComoConcluida.setText("Marcar como concluida");
        btnMarcarComoConcluida.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnGerarPDFdaOS.setBackground(new java.awt.Color(5, 28, 73));
        btnGerarPDFdaOS.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnGerarPDFdaOS.setForeground(new java.awt.Color(255, 255, 255));
        btnGerarPDFdaOS.setText("Gerar PDF da OS");
        btnGerarPDFdaOS.addActionListener(this::btnGerarPDFdaOSActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblStatusComprovante)
                    .addComponent(lblStatus)
                    .addComponent(btnMarcarComoConcluida, javax.swing.GroupLayout.DEFAULT_SIZE, 317, Short.MAX_VALUE)
                    .addComponent(btnGerarPDFdaOS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblStatusComprovante)
                .addGap(0, 0, 0)
                .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(btnMarcarComoConcluida, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btnGerarPDFdaOS, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

        btnVoltarParaOrdensDeServico.setBackground(new java.awt.Color(255, 255, 255));
        btnVoltarParaOrdensDeServico.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnVoltarParaOrdensDeServico.setForeground(new java.awt.Color(66, 72, 79));
        btnVoltarParaOrdensDeServico.setText("Voltar para ordens de serviço");
        btnVoltarParaOrdensDeServico.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtCliente2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtCliente2.setForeground(new java.awt.Color(66, 72, 79));
        txtCliente2.setText("AQUI SERÁ NOME DO CLIENTE");

        txtEquipamento2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtEquipamento2.setForeground(new java.awt.Color(66, 72, 79));
        txtEquipamento2.setText("AQUI SERÁ NOME DO EQUIPAMENTO");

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
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(btnVoltarParaOrdensDeServico, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnEditarOS, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(36, 36, 36)
                                        .addComponent(btnSalvarPecasDaOS, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(46, 46, 46)
                                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(32, 32, 32))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(txtCliente2)
                                        .addGap(10, 10, 10)
                                        .addComponent(txtEquipamento2))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(lblOrdensDeServico2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lblNumeroDaOS2)))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOrdensDeServico2)
                    .addComponent(lblNumeroDaOS2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCliente2)
                    .addComponent(txtEquipamento2))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditarOS, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalvarPecasDaOS, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltarParaOrdensDeServico, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(729, Short.MAX_VALUE))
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

    private void btnSalvarPecasDaOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarPecasDaOSActionPerformed
        navegarPara(new servicoRealizado(osAtual));
    }//GEN-LAST:event_btnSalvarPecasDaOSActionPerformed

    private void btnGerarPDFdaOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarPDFdaOSActionPerformed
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
            } catch (Exception erro) {
                JOptionPane.showMessageDialog(this, "Erro ao gerar PDF: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnGerarPDFdaOSActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditarOS;
    private javax.swing.JButton btnGerarPDFdaOS;
    private javax.swing.JButton btnMarcarComoConcluida;
    private javax.swing.JButton btnSalvarPecasDaOS;
    private javax.swing.JButton btnVoltarParaOrdensDeServico;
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
    private javax.swing.JLabel lblCondicoesRegistradasNaEntrada;
    private javax.swing.JLabel lblDadosDoAtendimento;
    private javax.swing.JLabel lblEquipamento;
    private javax.swing.JLabel lblItensRecebidos;
    private javax.swing.JLabel lblNumeroDaOS;
    private javax.swing.JLabel lblNumeroDaOS2;
    private javax.swing.JLabel lblOrdensDeServico;
    private javax.swing.JLabel lblOrdensDeServico2;
    private javax.swing.JLabel lblProblemaRelatado;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblStatusComprovante;
    private javax.swing.JLabel lblValorEstimado;
    private javax.swing.JLabel txtAbertura;
    private javax.swing.JLabel txtAvarias;
    private javax.swing.JLabel txtCliente;
    private javax.swing.JLabel txtCliente2;
    private javax.swing.JLabel txtEquipamento;
    private javax.swing.JLabel txtEquipamento2;
    private javax.swing.JLabel txtItensRecebidos;
    private javax.swing.JLabel txtProblemaRelatado;
    private javax.swing.JLabel txtValorEstimado;
    // End of variables declaration//GEN-END:variables
}
