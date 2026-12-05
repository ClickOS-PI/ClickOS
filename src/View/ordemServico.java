package View;

import Controller.OrdemServicoController;
import Model.OrdemServico;
import Persistence.ClienteDAO;
import Persistence.EquipamentoDAO;
import Persistence.OrdemServicoDAO;
import java.awt.Container;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class ordemServico extends javax.swing.JPanel {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
    private final OrdemServicoController osController = new OrdemServicoController(
            new OrdemServicoDAO(clienteDAO, equipamentoDAO),
            clienteDAO
    );

    private List<OrdemServico> listaOrdens = new ArrayList<>();

    public ordemServico() {
        initComponents();
        cmbStatus.setModel(new DefaultComboBoxModel<>(new String[]{
            "Todos os status",
            OrdemServico.ORCAMENTO,
            OrdemServico.ABERTA,
            OrdemServico.EM_ANDAMENTO,
            OrdemServico.CONCLUIDA
        }));

        bntNovaOS.addActionListener(evt -> navegarPara(new novaOrdemServico()));
        carregarOrdens("", "Todos os status");
    }

    private void carregarOrdens(String termo, String status) {
        try {
            listaOrdens = osController.buscar(termo, status);
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            DefaultTableModel model = new DefaultTableModel(
                    new String[]{"Nº da OS", "Cliente", "Equipamento", "Abertura", "Status"}, 0
            ) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            for (OrdemServico os : listaOrdens) {
                String clienteNome;
                if (os.getCliente() != null) {
                    clienteNome = os.getCliente().getNomeExibicao();
                } else {
                    clienteNome = "--";
                }

                String equipNome;
                if (os.getEquipamento() != null) {
                    equipNome = os.getEquipamento().toString();
                } else {
                    equipNome = "--";
                }

                String dataAbertura;
                if (os.getDataDeAbertura() != null) {
                    dataAbertura = os.getDataDeAbertura().format(fmt);
                } else {
                    dataAbertura = "--";
                }

                model.addRow(new Object[]{
                    os.getNumeroFormatado(),
                    clienteNome,
                    equipNome,
                    dataAbertura,
                    os.getStatus()
                });
            }

            tblNomeCelularPesquisa.setModel(model);
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar ordens de serviço: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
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

        jPanel1 = new javax.swing.JPanel();
        lblOrdensDeServico = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblNomeCelular = new javax.swing.JLabel();
        bntLimpar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblNomeCelularPesquisa = new javax.swing.JTable();
        bntAbrirOSSelecionada = new javax.swing.JButton();
        txtNomeCelularPesquisa = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        bntBuscar = new javax.swing.JButton();
        bntNovaOS = new javax.swing.JButton();

        setToolTipText("Ordem de Serviço");

        jPanel1.setToolTipText("Painel de Atendimento");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblOrdensDeServico.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblOrdensDeServico.setForeground(new java.awt.Color(5, 28, 73));
        lblOrdensDeServico.setText("Ordens de Serviço");
        jPanel1.add(lblOrdensDeServico, new org.netbeans.lib.awtextra.AbsoluteConstraints(29, 37, -1, -1));

        jLabel2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(123, 136, 152));
        jLabel2.setText("Pesquise por nome ou celular do cliente e consulte o histórico.");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(29, 84, -1, -1));

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblNomeCelular.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblNomeCelular.setForeground(new java.awt.Color(66, 72, 79));
        lblNomeCelular.setText("Nome ou celular do cliente");

        bntLimpar.setBackground(new java.awt.Color(255, 255, 255));
        bntLimpar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntLimpar.setForeground(new java.awt.Color(66, 72, 79));
        bntLimpar.setText("Limpar");
        bntLimpar.addActionListener(this::bntLimparActionPerformed);

        tblNomeCelularPesquisa.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        tblNomeCelularPesquisa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Nº da OS", "Cliente", "Equipamento", "Abertura", "Status"
            }
        ));
        tblNomeCelularPesquisa.setRowHeight(40);
        jScrollPane1.setViewportView(tblNomeCelularPesquisa);

        bntAbrirOSSelecionada.setBackground(new java.awt.Color(5, 28, 73));
        bntAbrirOSSelecionada.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntAbrirOSSelecionada.setForeground(new java.awt.Color(255, 255, 255));
        bntAbrirOSSelecionada.setText("Abrir OS selecionada");
        bntAbrirOSSelecionada.addActionListener(this::bntAbrirOSSelecionadaActionPerformed);

        txtNomeCelularPesquisa.setBackground(new java.awt.Color(255, 255, 255));
        txtNomeCelularPesquisa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblStatus.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblStatus.setForeground(new java.awt.Color(66, 72, 79));
        lblStatus.setText("Status");

        cmbStatus.setBackground(new java.awt.Color(255, 255, 255));
        cmbStatus.setForeground(new java.awt.Color(66, 72, 79));
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos os status", "Aberta", "Concluída", " " }));

        bntBuscar.setBackground(new java.awt.Color(255, 255, 255));
        bntBuscar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntBuscar.setForeground(new java.awt.Color(66, 72, 79));
        bntBuscar.setText("Buscar");
        bntBuscar.addActionListener(this::bntBuscarActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1143, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNomeCelular)
                            .addComponent(txtNomeCelularPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 568, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblStatus)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addComponent(bntBuscar)
                                .addGap(27, 27, 27)
                                .addComponent(bntLimpar)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(23, 23, 23))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(bntAbrirOSSelecionada)
                .addGap(15, 15, 15))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNomeCelular)
                    .addComponent(lblStatus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(bntBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(bntLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtNomeCelularPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(bntAbrirOSSelecionada, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(251, 251, 251))
        );

        bntNovaOS.setBackground(new java.awt.Color(5, 28, 73));
        bntNovaOS.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntNovaOS.setForeground(new java.awt.Color(255, 255, 255));
        bntNovaOS.setText("+ Nova OS");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(bntNovaOS))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(85, 85, 85)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(85, 85, 85))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(bntNovaOS, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(125, 125, 125)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 643, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(516, Short.MAX_VALUE))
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

    private void bntLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntLimparActionPerformed
        txtNomeCelularPesquisa.setText("");

        cmbStatus.setSelectedIndex(0);
        carregarOrdens("", "Todos os status");
    }//GEN-LAST:event_bntLimparActionPerformed

    private void bntAbrirOSSelecionadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntAbrirOSSelecionadaActionPerformed
        int linha = tblNomeCelularPesquisa.getSelectedRow();

        if (linha < 0 || linha >= listaOrdens.size()) {
            JOptionPane.showMessageDialog(this, "Selecione uma OS na tabela para abrir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        OrdemServico selecionada = listaOrdens.get(linha);
        if (selecionada.isConcluida()) {
            navegarPara(new registroLocalizadoHistorico(selecionada));
        } else {
            navegarPara(new OS(selecionada));
        }
    }//GEN-LAST:event_bntAbrirOSSelecionadaActionPerformed

    private void bntBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntBuscarActionPerformed
        String termo = txtNomeCelularPesquisa.getText().trim();
        String status = (String) cmbStatus.getSelectedItem();
        
        carregarOrdens(termo, status);
    }//GEN-LAST:event_bntBuscarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bntAbrirOSSelecionada;
    private javax.swing.JButton bntBuscar;
    private javax.swing.JButton bntLimpar;
    private javax.swing.JButton bntNovaOS;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNomeCelular;
    private javax.swing.JLabel lblOrdensDeServico;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblNomeCelularPesquisa;
    private javax.swing.JTextField txtNomeCelularPesquisa;
    // End of variables declaration//GEN-END:variables
}
