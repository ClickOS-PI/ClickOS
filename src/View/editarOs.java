package View;

import Controller.OrdemServicoController;
import Model.OrdemServico;
import Persistence.ClienteDAO;
import Persistence.EquipamentoDAO;
import Persistence.OrdemServicoDAO;
import java.awt.Container;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class editarOs extends javax.swing.JPanel {

    private OrdemServico osAtual;
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
    private final OrdemServicoController osController = new OrdemServicoController(
            new OrdemServicoDAO(clienteDAO, equipamentoDAO),
            clienteDAO
    );

    public editarOs() {
        initComponents();
        buttonGroup1.clearSelection();
        carregarStatus();

        btnCancelar.addActionListener(evt -> voltarParaOS());
    }

    public editarOs(OrdemServico os) {
        this.osAtual = os;

        initComponents();
        buttonGroup1.clearSelection();
        carregarStatus();

        btnCancelar.addActionListener(evt -> voltarParaOS());
        carregarDados();
    }

    private void carregarStatus() {
        cmbStatus.setModel(new DefaultComboBoxModel<>(new String[]{
            OrdemServico.ORCAMENTO,
            OrdemServico.ABERTA,
            OrdemServico.EM_ANDAMENTO,
            OrdemServico.CONCLUIDA
        }));
    }

    private void carregarDados() {
        if (osAtual == null) {
            return;
        }

        lblNumeroOS.setText(osAtual.getNumeroFormatado());
        lblNumeroOS2.setText(osAtual.getNumeroFormatado());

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

        cmbStatus.setSelectedItem(osAtual.getStatus());

        if (osAtual.getDescricaoDoProblema() != null) {
            txtRelatoCliente.setText(osAtual.getDescricaoDoProblema());
        } else {
            txtRelatoCliente.setText("");
        }

        String avarias;
        if (osAtual.getAvariasNaEntrada() != null) {
            avarias = osAtual.getAvariasNaEntrada();
        } else {
            avarias = "--";
        }

        String itens;
        if (osAtual.getItensRecebidos() != null) {
            itens = osAtual.getItensRecebidos();
        } else {
            itens = "--";
        }

        txtCondicoesRegistradasEntrada.setText("<html>Avarias: " + avarias + "<br>Itens recebidos: " + itens + "</html>");
    }

    private void voltarParaOS() {
        if (osAtual != null) {
            if (osAtual.isConcluida()) {
                navegarPara(new registroLocalizadoHistorico(osAtual));
            } else {
                navegarPara(new OS(osAtual));
            }
        } else {
            navegarPara(new ordemServico());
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
        lblRelatoCliente = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtRelatoCliente = new javax.swing.JTextArea();
        lblCondicoesRegistradasEntrada = new javax.swing.JLabel();
        txtCondicoesRegistradasEntrada = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        jPanel8 = new javax.swing.JPanel();
        lblNumeroOS = new javax.swing.JLabel();
        lblOrdensServico = new javax.swing.JLabel();
        lblEditarOS = new javax.swing.JLabel();
        lblNumeroOS2 = new javax.swing.JLabel();
        btnCancelar = new javax.swing.JButton();
        btnSalvarEdicao = new javax.swing.JButton();

        setToolTipText("Editar OS");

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

        lblRelatoCliente.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblRelatoCliente.setForeground(new java.awt.Color(66, 72, 79));
        lblRelatoCliente.setText("Relato do cliente *");

        lblStatus.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblStatus.setForeground(new java.awt.Color(66, 72, 79));
        lblStatus.setText("Status");

        txtRelatoCliente.setBackground(new java.awt.Color(255, 255, 255));
        txtRelatoCliente.setColumns(20);
        txtRelatoCliente.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtRelatoCliente.setForeground(new java.awt.Color(0, 0, 0));
        txtRelatoCliente.setRows(5);
        txtRelatoCliente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane1.setViewportView(txtRelatoCliente);

        lblCondicoesRegistradasEntrada.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblCondicoesRegistradasEntrada.setForeground(new java.awt.Color(66, 72, 79));
        lblCondicoesRegistradasEntrada.setText("Condições registradas na entrada");

        txtCondicoesRegistradasEntrada.setBackground(new java.awt.Color(255, 255, 255));
        txtCondicoesRegistradasEntrada.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        txtCondicoesRegistradasEntrada.setForeground(new java.awt.Color(0, 0, 0));
        txtCondicoesRegistradasEntrada.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "(Selecione um Status)", "Orçamento", "Aberto", "Em Andamento", "Concluído" }));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(lblCondicoesRegistradasEntrada)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtCondicoesRegistradasEntrada, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblDadosDoAtendimento)
                                    .addComponent(lblCliente)
                                    .addComponent(lblRelatoCliente)
                                    .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(27, 27, 27)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtEquipamento, javax.swing.GroupLayout.PREFERRED_SIZE, 459, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblEquipamento))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(lblStatus)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 212, Short.MAX_VALUE))
                                    .addComponent(cmbStatus, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(26, 26, 26))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblDadosDoAtendimento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCliente)
                    .addComponent(lblEquipamento)
                    .addComponent(lblStatus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblRelatoCliente))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(cmbStatus, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(txtEquipamento, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblCondicoesRegistradasEntrada)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCondicoesRegistradasEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblNumeroOS.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNumeroOS.setForeground(new java.awt.Color(66, 72, 79));
        lblNumeroOS.setText("AQUI SERÁ O NUMERO DA OS");

        lblOrdensServico.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblOrdensServico.setForeground(new java.awt.Color(66, 72, 79));
        lblOrdensServico.setText("Ordens de serviço  /  OS");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(205, 205, 205)
                .addComponent(lblNumeroOS)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel8Layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(lblOrdensServico)
                    .addContainerGap(1166, Short.MAX_VALUE)))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addComponent(lblNumeroOS)
                .addContainerGap())
            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                    .addContainerGap(24, Short.MAX_VALUE)
                    .addComponent(lblOrdensServico)
                    .addContainerGap()))
        );

        lblEditarOS.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblEditarOS.setForeground(new java.awt.Color(5, 28, 73));
        lblEditarOS.setText("Editar OS");

        lblNumeroOS2.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNumeroOS2.setForeground(new java.awt.Color(66, 72, 79));
        lblNumeroOS2.setText("AQUI SERÁ O NUMERO DA OS");

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnCancelar.setForeground(new java.awt.Color(66, 72, 79));
        btnCancelar.setText("Cancelar");
        btnCancelar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnSalvarEdicao.setBackground(new java.awt.Color(5, 28, 73));
        btnSalvarEdicao.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSalvarEdicao.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvarEdicao.setText("Salvar edição");
        btnSalvarEdicao.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnSalvarEdicao.addActionListener(this::btnSalvarEdicaoActionPerformed);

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
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnSalvarEdicao, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(32, 32, 32))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(lblEditarOS)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblNumeroOS2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEditarOS)
                    .addComponent(lblNumeroOS2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalvarEdicao, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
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

    private void btnSalvarEdicaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarEdicaoActionPerformed
        if (osAtual == null) {
            JOptionPane.showMessageDialog(this, "Nenhuma OS carregada para edição.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String novoStatus = (String) cmbStatus.getSelectedItem();

            if (!osAtual.isConcluida()) {
                osController.alterarRelato(osAtual, txtRelatoCliente.getText().trim());
            }

            if (novoStatus != null && !novoStatus.equals(osAtual.getStatus())) {
                osController.alterarStatus(osAtual, novoStatus);
            }

            JOptionPane.showMessageDialog(this, "Ordem de Serviço atualizada com sucesso!");
            voltarParaOS();
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro ao salvar edição", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSalvarEdicaoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnSalvarEdicao;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblCondicoesRegistradasEntrada;
    private javax.swing.JLabel lblDadosDoAtendimento;
    private javax.swing.JLabel lblEditarOS;
    private javax.swing.JLabel lblEquipamento;
    private javax.swing.JLabel lblNumeroOS;
    private javax.swing.JLabel lblNumeroOS2;
    private javax.swing.JLabel lblOrdensServico;
    private javax.swing.JLabel lblRelatoCliente;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel txtCliente;
    private javax.swing.JLabel txtCondicoesRegistradasEntrada;
    private javax.swing.JLabel txtEquipamento;
    private javax.swing.JTextArea txtRelatoCliente;
    // End of variables declaration//GEN-END:variables
}
