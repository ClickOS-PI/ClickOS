package View;

import Controller.ClienteController;
import Model.Cliente;
import Model.PessoaFisica;
import Model.PessoaJuridica;
import Persistence.ClienteDAO;
import java.awt.Container;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class editarCliente extends javax.swing.JPanel {

    private Cliente clienteAtual;
    private final ClienteController clienteController = new ClienteController(new ClienteDAO());

    public editarCliente() {
        initComponents();
        buttonGroup1.clearSelection();

        btnCancelar.addActionListener(evt -> navegarPara(new cliente()));
    }

    public editarCliente(Cliente cliente) {
        this.clienteAtual = cliente;

        initComponents();
        buttonGroup1.clearSelection();

        btnCancelar.addActionListener(evt -> navegarPara(new cliente()));
        carregarDados();
    }

    private void carregarDados() {
        if (clienteAtual == null) {
            return;
        }

        if (clienteAtual instanceof PessoaFisica) {
            PessoaFisica pf = (PessoaFisica) clienteAtual;
            rbnPessoaFisica.setSelected(true);
            txtNomeCompleto_RazaoSocial.setText(pf.getNomeCompleto());

            if (pf.getNomeSocial() != null) {
                txtNomeSocial.setText(pf.getNomeSocial());
            } else {
                txtNomeSocial.setText("");
            }
            txtNomeSocial.setEnabled(true);
            txtCPF_CNPJ.setText(pf.getCPF());
        } else if (clienteAtual instanceof PessoaJuridica) {
            PessoaJuridica pj = (PessoaJuridica) clienteAtual;
            rbnPessoaJuridica.setSelected(true);
            txtNomeCompleto_RazaoSocial.setText(pj.getRazaoSocial());
            txtNomeSocial.setText("");
            txtNomeSocial.setEnabled(false);
            txtCPF_CNPJ.setText(pj.getCNPJ());
        }

        rbnPessoaFisica.setEnabled(false);
        rbnPessoaJuridica.setEnabled(false);
        txt_DDD.setText(clienteAtual.getTelefone_DDD());
        txtTelefone.setText(clienteAtual.getTelefone_Numero());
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
        lblTipoPessoa = new javax.swing.JLabel();
        lblEditarCliente = new javax.swing.JLabel();
        rbnPessoaFisica = new javax.swing.JRadioButton();
        rbnPessoaJuridica = new javax.swing.JRadioButton();
        lblNomeCompleto_RazaoSocial = new javax.swing.JLabel();
        txt_DDD = new javax.swing.JTextField();
        lblNomeSocial = new javax.swing.JLabel();
        txtNomeCompleto_RazaoSocial = new javax.swing.JTextField();
        lblCPF_CNPJ = new javax.swing.JLabel();
        txtNomeSocial = new javax.swing.JTextField();
        lblDDD = new javax.swing.JLabel();
        txtCPF_CNPJ = new javax.swing.JTextField();
        lblTelefone = new javax.swing.JLabel();
        txtTelefone = new javax.swing.JTextField();
        btnCancelar = new javax.swing.JButton();
        btnSalvarCliente = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();

        setToolTipText("Editar Cliente");

        jPanel1.setToolTipText("Painel de Atendimento");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblTipoPessoa.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblTipoPessoa.setForeground(new java.awt.Color(66, 72, 79));
        lblTipoPessoa.setText("Tipo de pessoa");

        lblEditarCliente.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblEditarCliente.setForeground(new java.awt.Color(5, 28, 73));
        lblEditarCliente.setText("Editar cliente");

        buttonGroup1.add(rbnPessoaFisica);
        rbnPessoaFisica.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        rbnPessoaFisica.setForeground(new java.awt.Color(66, 72, 79));
        rbnPessoaFisica.setText("Pessoa Física");
        rbnPessoaFisica.setBorderPainted(true);
        rbnPessoaFisica.addActionListener(this::rbnPessoaFisicaActionPerformed);

        buttonGroup1.add(rbnPessoaJuridica);
        rbnPessoaJuridica.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        rbnPessoaJuridica.setForeground(new java.awt.Color(66, 72, 79));
        rbnPessoaJuridica.setText("Pessoa Jurídica");
        rbnPessoaJuridica.setBorderPainted(true);

        lblNomeCompleto_RazaoSocial.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblNomeCompleto_RazaoSocial.setForeground(new java.awt.Color(66, 72, 79));
        lblNomeCompleto_RazaoSocial.setText("Nome completo/ Razão Social *");

        txt_DDD.setBackground(new java.awt.Color(255, 255, 255));
        txt_DDD.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txt_DDD.setForeground(new java.awt.Color(0, 0, 0));
        txt_DDD.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblNomeSocial.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblNomeSocial.setForeground(new java.awt.Color(66, 72, 79));
        lblNomeSocial.setText("Nome Social (opcional)");

        txtNomeCompleto_RazaoSocial.setBackground(new java.awt.Color(255, 255, 255));
        txtNomeCompleto_RazaoSocial.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtNomeCompleto_RazaoSocial.setForeground(new java.awt.Color(0, 0, 0));
        txtNomeCompleto_RazaoSocial.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblCPF_CNPJ.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblCPF_CNPJ.setForeground(new java.awt.Color(66, 72, 79));
        lblCPF_CNPJ.setText("CPF/ CNPJ *");

        txtNomeSocial.setBackground(new java.awt.Color(255, 255, 255));
        txtNomeSocial.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtNomeSocial.setForeground(new java.awt.Color(0, 0, 0));
        txtNomeSocial.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtNomeSocial.addActionListener(this::txtNomeSocialActionPerformed);

        lblDDD.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDDD.setForeground(new java.awt.Color(66, 72, 79));
        lblDDD.setText("DDD  *");

        txtCPF_CNPJ.setBackground(new java.awt.Color(255, 255, 255));
        txtCPF_CNPJ.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtCPF_CNPJ.setForeground(new java.awt.Color(0, 0, 0));
        txtCPF_CNPJ.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblTelefone.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblTelefone.setForeground(new java.awt.Color(66, 72, 79));
        lblTelefone.setText("Telefone *");

        txtTelefone.setBackground(new java.awt.Color(255, 255, 255));
        txtTelefone.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtTelefone.setForeground(new java.awt.Color(0, 0, 0));
        txtTelefone.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnCancelar.setForeground(new java.awt.Color(66, 72, 79));
        btnCancelar.setText("Cancelar");
        btnCancelar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnSalvarCliente.setBackground(new java.awt.Color(5, 28, 73));
        btnSalvarCliente.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSalvarCliente.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvarCliente.setText("Salvar Cliente");
        btnSalvarCliente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnSalvarCliente.addActionListener(this::btnSalvarClienteActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtNomeCompleto_RazaoSocial, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNomeSocial)
                                    .addComponent(txtNomeSocial, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblCPF_CNPJ)
                                    .addComponent(txtCPF_CNPJ, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(55, 55, 55))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTipoPessoa)
                            .addComponent(lblEditarCliente)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(rbnPessoaFisica, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(rbnPessoaJuridica, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblNomeCompleto_RazaoSocial))
                        .addContainerGap())
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDDD)
                            .addComponent(txt_DDD, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(49, 49, 49)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTelefone)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(txtTelefone)
                                .addGap(55, 55, 55))))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(btnSalvarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(lblEditarCliente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTipoPessoa)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbnPessoaFisica, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbnPessoaJuridica, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblNomeCompleto_RazaoSocial)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNomeCompleto_RazaoSocial, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNomeSocial)
                    .addComponent(lblCPF_CNPJ))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNomeSocial, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCPF_CNPJ, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDDD)
                    .addComponent(lblTelefone))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_DDD, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 282, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalvarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(69, 69, 69))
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
                .addContainerGap()
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel4)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(271, 271, 271)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(262, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(465, Short.MAX_VALUE))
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

    private void btnSalvarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarClienteActionPerformed
        if (clienteAtual == null) {
            JOptionPane.showMessageDialog(this, "Nenhum cliente carregado para edição.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            clienteController.alterar(
                    clienteAtual,
                    txtNomeCompleto_RazaoSocial.getText().trim(),
                    txtNomeSocial.getText().trim(),
                    txtCPF_CNPJ.getText().trim(),
                    txt_DDD.getText().trim(),
                    txtTelefone.getText().trim()
            );
            JOptionPane.showMessageDialog(this, "Cliente atualizado com sucesso!");
            navegarPara(new cliente());
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro ao editar cliente", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSalvarClienteActionPerformed

    private void rbnPessoaFisicaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbnPessoaFisicaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rbnPessoaFisicaActionPerformed

    private void txtNomeSocialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeSocialActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeSocialActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnSalvarCliente;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lblCPF_CNPJ;
    private javax.swing.JLabel lblDDD;
    private javax.swing.JLabel lblEditarCliente;
    private javax.swing.JLabel lblNomeCompleto_RazaoSocial;
    private javax.swing.JLabel lblNomeSocial;
    private javax.swing.JLabel lblTelefone;
    private javax.swing.JLabel lblTipoPessoa;
    private javax.swing.JRadioButton rbnPessoaFisica;
    private javax.swing.JRadioButton rbnPessoaJuridica;
    private javax.swing.JTextField txtCPF_CNPJ;
    private javax.swing.JTextField txtNomeCompleto_RazaoSocial;
    private javax.swing.JTextField txtNomeSocial;
    private javax.swing.JTextField txtTelefone;
    private javax.swing.JTextField txt_DDD;
    // End of variables declaration//GEN-END:variables
}
