package View;

import Controller.ClienteController;
import Model.Cliente;
import Persistence.ClienteDAO;
import java.awt.Container;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class novoCliente extends javax.swing.JPanel {

    private final ClienteController clienteController = new ClienteController(new ClienteDAO());

    public novoCliente() {
        initComponents();
        rdbPessoaFisica.setSelected(true);

        atualizarTipoPessoa();
        bntCancelar.addActionListener(evt -> navegarPara(new cliente()));
    }

    private void atualizarTipoPessoa() {
        boolean isPF = rdbPessoaFisica.isSelected();

        txtNomeSocial.setEnabled(isPF);
        if (!isPF) {
            txtNomeSocial.setText("");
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
        lblTipoPessoa = new javax.swing.JLabel();
        lblNovoCliente = new javax.swing.JLabel();
        rdbPessoaFisica = new javax.swing.JRadioButton();
        rdbPessoaJuridica = new javax.swing.JRadioButton();
        lblNomeCompleto_RazaoSocial = new javax.swing.JLabel();
        txtDDD = new javax.swing.JTextField();
        lblNomeSocial = new javax.swing.JLabel();
        txtNomeCompleto_RazaoSocial = new javax.swing.JTextField();
        lblCPF_CNPJ = new javax.swing.JLabel();
        txtNomeSocial = new javax.swing.JTextField();
        lblDDD = new javax.swing.JLabel();
        txtCPF_CNPJ = new javax.swing.JTextField();
        lblTelefone = new javax.swing.JLabel();
        txtTelefone = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        bntCancelar = new javax.swing.JButton();
        bntSalvarCliente = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        lblClientes = new javax.swing.JLabel();

        setToolTipText("Novo Cliente");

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

        lblNovoCliente.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblNovoCliente.setForeground(new java.awt.Color(5, 28, 73));
        lblNovoCliente.setText("Novo cliente");

        buttonGroup1.add(rdbPessoaFisica);
        rdbPessoaFisica.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        rdbPessoaFisica.setForeground(new java.awt.Color(66, 72, 79));
        rdbPessoaFisica.setText("Pessoa Física");
        rdbPessoaFisica.setBorder(null);
        rdbPessoaFisica.setBorderPainted(true);
        rdbPessoaFisica.addActionListener(this::rdbPessoaFisicaActionPerformed);

        buttonGroup1.add(rdbPessoaJuridica);
        rdbPessoaJuridica.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        rdbPessoaJuridica.setForeground(new java.awt.Color(66, 72, 79));
        rdbPessoaJuridica.setText("Pessoa Jurídica");
        rdbPessoaJuridica.setBorder(null);
        rdbPessoaJuridica.setBorderPainted(true);
        rdbPessoaJuridica.addActionListener(this::rdbPessoaJuridicaActionPerformed);

        lblNomeCompleto_RazaoSocial.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblNomeCompleto_RazaoSocial.setForeground(new java.awt.Color(66, 72, 79));
        lblNomeCompleto_RazaoSocial.setText("Nome completo/ Razão Social *");

        txtDDD.setBackground(new java.awt.Color(255, 255, 255));
        txtDDD.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtDDD.setForeground(new java.awt.Color(0, 0, 0));
        txtDDD.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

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

        jLabel2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(123, 136, 152));
        jLabel2.setText("Informe o DDD separado do número do telefone.");

        bntCancelar.setBackground(new java.awt.Color(255, 255, 255));
        bntCancelar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntCancelar.setForeground(new java.awt.Color(66, 72, 79));
        bntCancelar.setText("Cancelar");
        bntCancelar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        bntSalvarCliente.setBackground(new java.awt.Color(5, 28, 73));
        bntSalvarCliente.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntSalvarCliente.setForeground(new java.awt.Color(255, 255, 255));
        bntSalvarCliente.setText("Salvar Cliente");
        bntSalvarCliente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bntSalvarCliente.addActionListener(this::bntSalvarClienteActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(0, 0, Short.MAX_VALUE))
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
                            .addComponent(lblNovoCliente)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(rdbPessoaFisica, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(rdbPessoaJuridica, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblNomeCompleto_RazaoSocial))
                        .addContainerGap())
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDDD)
                            .addComponent(txtDDD, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(49, 49, 49)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTelefone)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(txtTelefone)
                                .addGap(55, 55, 55))))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(bntCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(bntSalvarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(lblNovoCliente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTipoPessoa)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdbPessoaFisica, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rdbPessoaJuridica, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(txtDDD, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 256, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bntCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bntSalvarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(69, 69, 69))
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
                .addContainerGap()
                .addComponent(lblClientes)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblClientes)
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

    private void bntSalvarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntSalvarClienteActionPerformed
        if (!rdbPessoaFisica.isSelected() && !rdbPessoaJuridica.isSelected()) {
            JOptionPane.showMessageDialog(this, "Selecione Pessoa Física ou Pessoa Jurídica.", "Campo obrigatório", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String tipo;
            if (rdbPessoaFisica.isSelected()) {
                tipo = "PF";
            } else {
                tipo = "PJ";
            }

            Cliente salvo = clienteController.incluir(
                    tipo,
                    txtNomeCompleto_RazaoSocial.getText().trim(),
                    txtNomeSocial.getText().trim(),
                    txtCPF_CNPJ.getText().trim(),
                    txtDDD.getText().trim(),
                    txtTelefone.getText().trim()
            );
            
            JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso: " + salvo.getNomeExibicao());
            navegarPara(new cliente());
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro ao cadastrar cliente", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_bntSalvarClienteActionPerformed

    private void rdbPessoaFisicaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbPessoaFisicaActionPerformed
        atualizarTipoPessoa();
    }//GEN-LAST:event_rdbPessoaFisicaActionPerformed

    private void txtNomeSocialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeSocialActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeSocialActionPerformed

    private void rdbPessoaJuridicaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbPessoaJuridicaActionPerformed
        atualizarTipoPessoa();
    }//GEN-LAST:event_rdbPessoaJuridicaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bntCancelar;
    private javax.swing.JButton bntSalvarCliente;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lblCPF_CNPJ;
    private javax.swing.JLabel lblClientes;
    private javax.swing.JLabel lblDDD;
    private javax.swing.JLabel lblNomeCompleto_RazaoSocial;
    private javax.swing.JLabel lblNomeSocial;
    private javax.swing.JLabel lblNovoCliente;
    private javax.swing.JLabel lblTelefone;
    private javax.swing.JLabel lblTipoPessoa;
    private javax.swing.JRadioButton rdbPessoaFisica;
    private javax.swing.JRadioButton rdbPessoaJuridica;
    private javax.swing.JTextField txtCPF_CNPJ;
    private javax.swing.JTextField txtDDD;
    private javax.swing.JTextField txtNomeCompleto_RazaoSocial;
    private javax.swing.JTextField txtNomeSocial;
    private javax.swing.JTextField txtTelefone;
    // End of variables declaration//GEN-END:variables
}
