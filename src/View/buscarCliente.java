package View;

import Controller.ClienteController;
import Model.Cliente;
import Persistence.ClienteDAO;
import java.awt.Container;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class buscarCliente extends javax.swing.JPanel {
    
    private final ClienteController clienteController = new ClienteController(new ClienteDAO());

    public buscarCliente() {
        initComponents();
        buttonGroup1.clearSelection();
        configurarBotoes();
    }

    private void configurarBotoes() {
        btnBuscar.addActionListener(evt -> realizarBusca());
        jButton7.addActionListener(evt -> navegarPara(new cliente()));
    }

    private void realizarBusca() {
        try {
            String termo = txtBusca.getText().trim();
            List<Cliente> encontrados = clienteController.buscar(termo);

            if (encontrados.isEmpty()) {
                lblTextoInformativo.setText("Nenhum cliente encontrado");
                lblTextoInformativo2.setText("Confira o termo pesquisado ou cadastre um novo cliente.");
            } else {
                Cliente primeiro = encontrados.get(0);
                String telefone = primeiro.getTelefoneFormatado(primeiro.getTelefone_DDD(), primeiro.getTelefone_Numero());
                lblTextoInformativo.setText(encontrados.size() + " cliente(s) encontrado(s): " + primeiro.getNomeExibicao());
                lblTextoInformativo2.setText("Documento: " + primeiro.getDocumento() + " | Telefone: " + telefone);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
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
        lblNomeCPFCNPJouTelefone = new javax.swing.JLabel();
        txtBusca = new javax.swing.JTextField();
        jButton7 = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        lblTextoInformativo = new javax.swing.JLabel();
        lblTextoInformativo2 = new javax.swing.JLabel();
        btnSalvarCliente1 = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        lblClientes = new javax.swing.JLabel();
        lblClientes2 = new javax.swing.JLabel();
        lblConsulteOCadastroEOHistoricoPorNomeCPFCNPJouTelefone = new javax.swing.JLabel();

        setToolTipText("Buscar Cliente");

        jPanel1.setToolTipText("Cliente");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblNomeCPFCNPJouTelefone.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNomeCPFCNPJouTelefone.setForeground(new java.awt.Color(66, 72, 79));
        lblNomeCPFCNPJouTelefone.setText("Nome, CPF, CNPJ ou telefone");

        txtBusca.setBackground(new java.awt.Color(255, 255, 255));
        txtBusca.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtBusca.setForeground(new java.awt.Color(0, 0, 0));
        txtBusca.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jButton7.setBackground(new java.awt.Color(255, 255, 255));
        jButton7.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jButton7.setForeground(new java.awt.Color(66, 72, 79));
        jButton7.setText("Voltar à consulta");
        jButton7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnBuscar.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(66, 72, 79));
        btnBuscar.setText("Buscar");
        btnBuscar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblTextoInformativo.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTextoInformativo.setForeground(new java.awt.Color(66, 72, 79));
        lblTextoInformativo.setText("INFORMAR SE O CLIENTE FOI ENCONTRADO OU NÃO");

        lblTextoInformativo2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblTextoInformativo2.setForeground(new java.awt.Color(66, 72, 79));
        lblTextoInformativo2.setText("Confira o termo pesquisado ou cadastre um novo cliente.");

        btnSalvarCliente1.setBackground(new java.awt.Color(5, 28, 73));
        btnSalvarCliente1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSalvarCliente1.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvarCliente1.setText("Cadastrar cliente");
        btnSalvarCliente1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnSalvarCliente1.addActionListener(this::btnSalvarCliente1ActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(lblNomeCPFCNPJouTelefone)
                        .addContainerGap(566, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTextoInformativo2)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(txtBusca, javax.swing.GroupLayout.PREFERRED_SIZE, 497, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblTextoInformativo)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(btnSalvarCliente1, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 53, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(lblNomeCPFCNPJouTelefone)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBusca, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addComponent(lblTextoInformativo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTextoInformativo2)
                .addGap(30, 30, 30)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalvarCliente1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(230, Short.MAX_VALUE))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblClientes.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblClientes.setForeground(new java.awt.Color(66, 72, 79));
        lblClientes.setText("Clientes");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(lblClientes)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblClientes)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lblClientes2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblClientes2.setForeground(new java.awt.Color(5, 28, 73));
        lblClientes2.setText("Clientes");

        lblConsulteOCadastroEOHistoricoPorNomeCPFCNPJouTelefone.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblConsulteOCadastroEOHistoricoPorNomeCPFCNPJouTelefone.setForeground(new java.awt.Color(66, 72, 79));
        lblConsulteOCadastroEOHistoricoPorNomeCPFCNPJouTelefone.setText("Consulte o cadastro e o histórico por nome, CPF, CNPJ ou telefone.");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblConsulteOCadastroEOHistoricoPorNomeCPFCNPJouTelefone)
                                    .addComponent(lblClientes2)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(221, 221, 221)
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 293, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(lblClientes2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblConsulteOCadastroEOHistoricoPorNomeCPFCNPJouTelefone)
                .addGap(128, 128, 128)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(608, Short.MAX_VALUE))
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
        navegarPara(new cadastrarCliente());
    }//GEN-LAST:event_btnSalvarCliente1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnSalvarCliente1;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lblClientes;
    private javax.swing.JLabel lblClientes2;
    private javax.swing.JLabel lblConsulteOCadastroEOHistoricoPorNomeCPFCNPJouTelefone;
    private javax.swing.JLabel lblNomeCPFCNPJouTelefone;
    private javax.swing.JLabel lblTextoInformativo;
    private javax.swing.JLabel lblTextoInformativo2;
    private javax.swing.JTextField txtBusca;
    // End of variables declaration//GEN-END:variables
}
