package View;

import Controller.ClienteController;
import Controller.OrdemServicoController;
import Model.Cliente;
import Model.OrdemServico;
import Persistence.ClienteDAO;
import Persistence.EquipamentoDAO;
import Persistence.OrdemServicoDAO;
import java.awt.Container;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class cliente extends javax.swing.JPanel {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
    private final ClienteController clienteController = new ClienteController(clienteDAO);
    private final OrdemServicoController osController = new OrdemServicoController(
            new OrdemServicoDAO(clienteDAO, equipamentoDAO),
            clienteDAO
    );

    private List<Cliente> listaClientes = new ArrayList<>();
    private List<OrdemServico> listaHistoricoOS = new ArrayList<>();

    public cliente() {
        initComponents();

        buttonGroup1.clearSelection();
        btnVerTodasAsOrdens.addActionListener(evt -> navegarPara(new ordemServico()));
        tblClientesEncontrados.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                carregarHistoricoClienteSelecionado();
            }
        });
        carregarClientes(null);
    }

    private void carregarClientes(String termo) {
        try {
            if (termo == null || termo.isEmpty()) {
                listaClientes = clienteController.listar();
            } else {
                listaClientes = clienteController.buscar(termo);
            }

            DefaultTableModel model = new DefaultTableModel(
                    new String[]{"Nome / Razão social", "Telefone"}, 0
            ) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            for (Cliente cliente : listaClientes) {
                String tel = cliente.getTelefoneFormatado(cliente.getTelefone_DDD(), cliente.getTelefone_Numero());
                model.addRow(new Object[]{cliente.getNomeExibicao(), tel});
            }
            tblClientesEncontrados.setModel(model);

            limparHistorico();

            if (listaClientes.isEmpty() && termo != null && !termo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhum cliente encontrado para: " + termo);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar clientes: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarHistoricoClienteSelecionado() {
        int linha = tblClientesEncontrados.getSelectedRow();

        if (linha < 0 || linha >= listaClientes.size()) {
            limparHistorico();
            return;
        }

        Cliente selecionado = listaClientes.get(linha);
        jLabel8.setText(selecionado.getNomeExibicao());

        try {
            listaHistoricoOS = osController.historicoDoCliente(selecionado);
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            DefaultTableModel model = new DefaultTableModel(
                    new String[]{"OS", "Abertura", "Status"}, 0
            ) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            for (OrdemServico os : listaHistoricoOS) {
                String data;
                if (os.getDataDeAbertura() != null) {
                    data = os.getDataDeAbertura().format(fmt);
                } else {
                    data = "--";
                }
                model.addRow(new Object[]{os.getNumeroFormatado(), data, os.getStatus()});
            }
            tblHistoricoDeNomeDoCliente.setModel(model);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar histórico: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparHistorico() {
        jLabel8.setText("Nenhum selecionado");

        listaHistoricoOS = new ArrayList<>();

        tblHistoricoDeNomeDoCliente.setModel(new DefaultTableModel(new String[]{"OS", "Abertura", "Status"}, 0));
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
        lblNomeCPFCNPJTelefone = new javax.swing.JLabel();
        txtNomeCPFCNPJTelefone = new javax.swing.JTextField();
        btnEditarClientes = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientesEncontrados = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        btnSalvarCliente1 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblHistoricoDeNomeDoCliente = new javax.swing.JTable();
        btnAbrirOSSelecionada = new javax.swing.JButton();
        btnVerTodasAsOrdens = new javax.swing.JButton();

        setToolTipText("Cadastrar Cliente");

        jPanel1.setToolTipText("Cliente");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblNomeCPFCNPJTelefone.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNomeCPFCNPJTelefone.setForeground(new java.awt.Color(66, 72, 79));
        lblNomeCPFCNPJTelefone.setText("Nome, CPF, CNPJ ou telefone");

        txtNomeCPFCNPJTelefone.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtNomeCPFCNPJTelefone.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnEditarClientes.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnEditarClientes.setForeground(new java.awt.Color(66, 72, 79));
        btnEditarClientes.setText("Editar Clientes");
        btnEditarClientes.addActionListener(this::btnEditarClientesActionPerformed);

        btnBuscar.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(66, 72, 79));
        btnBuscar.setText("Buscar");
        btnBuscar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        tblClientesEncontrados.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblClientesEncontrados.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        tblClientesEncontrados.setForeground(new java.awt.Color(66, 72, 79));
        tblClientesEncontrados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Nome / Razão social", "Telefone"
            }
        ));
        tblClientesEncontrados.setRowHeight(30);
        jScrollPane1.setViewportView(tblClientesEncontrados);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(lblNomeCPFCNPJTelefone)
                        .addContainerGap(535, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(txtNomeCPFCNPJTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, 497, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btnEditarClientes))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(lblNomeCPFCNPJTelefone)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNomeCPFCNPJTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 309, Short.MAX_VALUE)
                .addComponent(btnEditarClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(125, 125, 125))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(66, 72, 79));
        jLabel4.setText("Clientes");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel4)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jLabel5.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(5, 28, 73));
        jLabel5.setText("Clientes");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(66, 72, 79));
        jLabel6.setText("Consulte o cadastro e o histórico por nome, CPF, CNPJ ou telefone.");

        btnSalvarCliente1.setBackground(new java.awt.Color(5, 28, 73));
        btnSalvarCliente1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSalvarCliente1.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvarCliente1.setText("+ Novo cliente");
        btnSalvarCliente1.addActionListener(this::btnSalvarCliente1ActionPerformed);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel7.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(66, 72, 79));
        jLabel7.setText("Histórico de ");

        jLabel8.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(66, 72, 79));
        jLabel8.setText("nome do cliente");

        tblHistoricoDeNomeDoCliente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblHistoricoDeNomeDoCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "OS", "Abertura", "Status"
            }
        ));
        tblHistoricoDeNomeDoCliente.setRowHeight(30);
        jScrollPane2.setViewportView(tblHistoricoDeNomeDoCliente);

        btnAbrirOSSelecionada.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnAbrirOSSelecionada.setForeground(new java.awt.Color(66, 72, 79));
        btnAbrirOSSelecionada.setText("Abrir OS selecionada");
        btnAbrirOSSelecionada.addActionListener(this::btnAbrirOSSelecionadaActionPerformed);

        btnVerTodasAsOrdens.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnVerTodasAsOrdens.setForeground(new java.awt.Color(66, 72, 79));
        btnVerTodasAsOrdens.setText("Ver todas as ordens");
        btnVerTodasAsOrdens.addActionListener(this::btnVerTodasAsOrdensActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel8))
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btnVerTodasAsOrdens, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAbrirOSSelecionada, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(95, 95, 95)
                .addComponent(btnAbrirOSSelecionada, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnVerTodasAsOrdens, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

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
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSalvarCliente1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(36, 36, 36))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel6))
                    .addComponent(btnSalvarCliente1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(491, Short.MAX_VALUE))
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

    private void btnSalvarCliente1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarCliente1ActionPerformed
        navegarPara(new novoCliente());
    }//GEN-LAST:event_btnSalvarCliente1ActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        carregarClientes(txtNomeCPFCNPJTelefone.getText().trim());
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnAbrirOSSelecionadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbrirOSSelecionadaActionPerformed
        int linha = tblHistoricoDeNomeDoCliente.getSelectedRow();
        if (linha < 0 || linha >= listaHistoricoOS.size()) {
            JOptionPane.showMessageDialog(this, "Selecione uma OS no histórico para abrir.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        navegarPara(new OS(listaHistoricoOS.get(linha)));
    }//GEN-LAST:event_btnAbrirOSSelecionadaActionPerformed

    private void btnVerTodasAsOrdensActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerTodasAsOrdensActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnVerTodasAsOrdensActionPerformed

    private void btnEditarClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarClientesActionPerformed
        int linha = tblClientesEncontrados.getSelectedRow();
        if (linha < 0 || linha >= listaClientes.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente na tabela para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        navegarPara(new editarCliente(listaClientes.get(linha)));
    }//GEN-LAST:event_btnEditarClientesActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrirOSSelecionada;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditarClientes;
    private javax.swing.JButton btnSalvarCliente1;
    private javax.swing.JButton btnVerTodasAsOrdens;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblNomeCPFCNPJTelefone;
    private javax.swing.JTable tblClientesEncontrados;
    private javax.swing.JTable tblHistoricoDeNomeDoCliente;
    private javax.swing.JTextField txtNomeCPFCNPJTelefone;
    // End of variables declaration//GEN-END:variables
}
