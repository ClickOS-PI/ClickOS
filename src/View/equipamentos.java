package View;

import Controller.ClienteController;
import Controller.EquipamentoController;
import Controller.OrdemServicoController;
import Model.Cliente;
import Model.Equipamento;
import Persistence.ClienteDAO;
import Persistence.EquipamentoDAO;
import Persistence.OrdemServicoDAO;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class equipamentos extends javax.swing.JPanel {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
    private final ClienteController clienteController = new ClienteController(clienteDAO);
    private final EquipamentoController equipamentoController = new EquipamentoController(equipamentoDAO);
    private final OrdemServicoController osController = new OrdemServicoController(
            new OrdemServicoDAO(clienteDAO, equipamentoDAO),
            clienteDAO
    );

    private List<Cliente> listaClientes = new ArrayList<>();
    private List<Equipamento> listaEquipamentos = new ArrayList<>();

    public equipamentos() {
        initComponents();
        buttonGroup1.clearSelection();

        carregarClientesNoCombo();
        carregarTodosEquipamentos();
    }

    private void carregarClientesNoCombo() {
        try {
            listaClientes = clienteController.listar();
            DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
            model.addElement("(Selecione um cliente)");

            for (Cliente cliente : listaClientes) {
                model.addElement(cliente.getNomeExibicao());
            }

            cmbClienteSolicitante.setModel(model);
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar clientes: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarTodosEquipamentos() {
        try {
            listaEquipamentos = equipamentoController.listar();
            preencherTabela(listaEquipamentos, "--");
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar equipamentos: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void preencherTabela(List<Equipamento> equipamentosLista, String nomeSolicitante) {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Equipamento", "No de série", "Solicitante na OS"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Equipamento equipamento : equipamentosLista) {
            String serie;
            if (equipamento.getNumeroDeSerie() != null && !equipamento.getNumeroDeSerie().trim().isEmpty()) {
                serie = equipamento.getNumeroDeSerie();
            } else {
                serie = "--";
            }
            model.addRow(new Object[]{equipamento.toString(), serie, nomeSolicitante});
        }

        tblClienteSolicitante.setModel(model);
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
        lblClienteSolicitante = new javax.swing.JLabel();
        btnEditarEquipamento = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClienteSolicitante = new javax.swing.JTable();
        cmbClienteSolicitante = new javax.swing.JComboBox<>();
        jPanel8 = new javax.swing.JPanel();
        lblEquipamentos = new javax.swing.JLabel();
        lblEquipamentos2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        btnNovoEquipamento = new javax.swing.JButton();

        setToolTipText("Equipamentos");

        jPanel1.setToolTipText("Cliente");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblClienteSolicitante.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblClienteSolicitante.setForeground(new java.awt.Color(66, 72, 79));
        lblClienteSolicitante.setText("Cliente solicitante");

        btnEditarEquipamento.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnEditarEquipamento.setForeground(new java.awt.Color(66, 72, 79));
        btnEditarEquipamento.setText("Editar equipamento");
        btnEditarEquipamento.addActionListener(this::btnEditarEquipamentoActionPerformed);

        tblClienteSolicitante.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblClienteSolicitante.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        tblClienteSolicitante.setForeground(new java.awt.Color(66, 72, 79));
        tblClienteSolicitante.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Equipamento", "No de série", "Solicitante na OS"
            }
        ));
        tblClienteSolicitante.setRowHeight(30);
        jScrollPane1.setViewportView(tblClienteSolicitante);

        cmbClienteSolicitante.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        cmbClienteSolicitante.setForeground(new java.awt.Color(66, 72, 79));
        cmbClienteSolicitante.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "(Selecione um cliente)" }));
        cmbClienteSolicitante.addActionListener(this::cmbClienteSolicitanteActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(lblClienteSolicitante)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEditarEquipamento, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbClienteSolicitante, javax.swing.GroupLayout.PREFERRED_SIZE, 469, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 72, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(lblClienteSolicitante)
                .addGap(18, 18, 18)
                .addComponent(cmbClienteSolicitante, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 314, Short.MAX_VALUE)
                .addComponent(btnEditarEquipamento, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(125, 125, 125))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblEquipamentos.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblEquipamentos.setForeground(new java.awt.Color(66, 72, 79));
        lblEquipamentos.setText("Equipamentos");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(lblEquipamentos)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblEquipamentos)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lblEquipamentos2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblEquipamentos2.setForeground(new java.awt.Color(5, 28, 73));
        lblEquipamentos2.setText("Equipamentos");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(66, 72, 79));
        jLabel6.setText("Selecione um cliente para consultar os equipamentos atendidos nas ordens de serviço dele.");

        btnNovoEquipamento.setBackground(new java.awt.Color(5, 28, 73));
        btnNovoEquipamento.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnNovoEquipamento.setForeground(new java.awt.Color(255, 255, 255));
        btnNovoEquipamento.setText("+ Novo equipamento");
        btnNovoEquipamento.addActionListener(this::btnNovoEquipamentoActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(lblEquipamentos2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnNovoEquipamento)
                .addGap(36, 36, 36))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(241, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(241, 241, 241))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(lblEquipamentos2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel6))
                    .addComponent(btnNovoEquipamento, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(45, 45, 45)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(442, Short.MAX_VALUE))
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

    private void btnNovoEquipamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoEquipamentoActionPerformed
        navegarPara(new novoEquipamento());
    }//GEN-LAST:event_btnNovoEquipamentoActionPerformed

    private void cmbClienteSolicitanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbClienteSolicitanteActionPerformed
        int indice = cmbClienteSolicitante.getSelectedIndex();

        if (indice <= 0) {
            carregarTodosEquipamentos();
            return;
        }

        Cliente clienteSelecionado = listaClientes.get(indice - 1);

        try {
            listaEquipamentos = osController.equipamentoDoCliente(clienteSelecionado);
            preencherTabela(listaEquipamentos, clienteSelecionado.getNomeExibicao());
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, "Erro ao consultar equipamentos do cliente: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_cmbClienteSolicitanteActionPerformed

    private void btnEditarEquipamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarEquipamentoActionPerformed
        int linha = tblClienteSolicitante.getSelectedRow();

        if (linha < 0 || linha >= listaEquipamentos.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um equipamento na tabela para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        navegarPara(new editarEquipamento(listaEquipamentos.get(linha)));
    }//GEN-LAST:event_btnEditarEquipamentoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditarEquipamento;
    private javax.swing.JButton btnNovoEquipamento;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cmbClienteSolicitante;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblClienteSolicitante;
    private javax.swing.JLabel lblEquipamentos;
    private javax.swing.JLabel lblEquipamentos2;
    private javax.swing.JTable tblClienteSolicitante;
    // End of variables declaration//GEN-END:variables
}
