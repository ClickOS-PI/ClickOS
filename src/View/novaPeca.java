package View;

import Controller.PecasController;
import Model.Pecas;
import Persistence.PecasDAO;
import java.awt.Container;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class novaPeca extends javax.swing.JPanel {

    private final PecasController pecasController = new PecasController(new PecasDAO());

    public novaPeca() {
        initComponents();
        buttonGroup1.clearSelection();

        bntVoltar.addActionListener(evt -> navegarPara(new servicoPecas2()));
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
        jLabel3 = new javax.swing.JLabel();
        lblNovaPeca = new javax.swing.JLabel();
        lblNomePeca = new javax.swing.JLabel();
        lblDescricaoPeca = new javax.swing.JLabel();
        txtNomePeca = new javax.swing.JTextField();
        lblValorUnitario = new javax.swing.JLabel();
        txtDescricaoPeca = new javax.swing.JTextField();
        txtValorUnitario = new javax.swing.JTextField();
        bntVoltar = new javax.swing.JButton();
        bntSalvar = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        lblServicosPecas = new javax.swing.JLabel();

        setToolTipText("Nova Peça");

        jPanel1.setToolTipText("Painel de Atendimento");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        jLabel3.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(66, 72, 79));
        jLabel3.setText("Preencha o campo obrigatório para incluir o registro no cadastro.");

        lblNovaPeca.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblNovaPeca.setForeground(new java.awt.Color(5, 28, 73));
        lblNovaPeca.setText("Nova peça");

        lblNomePeca.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblNomePeca.setForeground(new java.awt.Color(66, 72, 79));
        lblNomePeca.setText("Nome da peça *");

        lblDescricaoPeca.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDescricaoPeca.setForeground(new java.awt.Color(66, 72, 79));
        lblDescricaoPeca.setText("Descrição da peça *");

        txtNomePeca.setBackground(new java.awt.Color(255, 255, 255));
        txtNomePeca.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtNomePeca.setForeground(new java.awt.Color(0, 0, 0));
        txtNomePeca.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblValorUnitario.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblValorUnitario.setForeground(new java.awt.Color(66, 72, 79));
        lblValorUnitario.setText("Valor unitário (R$) *");

        txtDescricaoPeca.setBackground(new java.awt.Color(255, 255, 255));
        txtDescricaoPeca.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtDescricaoPeca.setForeground(new java.awt.Color(0, 0, 0));
        txtDescricaoPeca.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtDescricaoPeca.addActionListener(this::txtDescricaoPecaActionPerformed);

        txtValorUnitario.setBackground(new java.awt.Color(255, 255, 255));
        txtValorUnitario.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtValorUnitario.setForeground(new java.awt.Color(0, 0, 0));
        txtValorUnitario.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        bntVoltar.setBackground(new java.awt.Color(255, 255, 255));
        bntVoltar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntVoltar.setForeground(new java.awt.Color(66, 72, 79));
        bntVoltar.setText("Voltar");
        bntVoltar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        bntSalvar.setBackground(new java.awt.Color(5, 28, 73));
        bntSalvar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntSalvar.setForeground(new java.awt.Color(255, 255, 255));
        bntSalvar.setText("Salvar");
        bntSalvar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bntSalvar.addActionListener(this::bntSalvarActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(bntVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(bntSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(lblNovaPeca)
                            .addComponent(lblNomePeca))
                        .addContainerGap(436, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtNomePeca, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDescricaoPeca, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtValorUnitario, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblValorUnitario, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblDescricaoPeca, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(55, 55, 55))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(lblNovaPeca)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(lblNomePeca)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNomePeca, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblDescricaoPeca)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtDescricaoPeca, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblValorUnitario)
                .addGap(18, 18, 18)
                .addComponent(txtValorUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 132, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bntVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bntSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(69, 69, 69))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblServicosPecas.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblServicosPecas.setForeground(new java.awt.Color(66, 72, 79));
        lblServicosPecas.setText("Serviços e peças");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblServicosPecas)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblServicosPecas)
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
                .addContainerGap(235, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(647, Short.MAX_VALUE))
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

    private void bntSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntSalvarActionPerformed
        try {
            Pecas salva = pecasController.incluir(
                    txtNomePeca.getText().trim(),
                    txtDescricaoPeca.getText().trim(),
                    txtValorUnitario.getText().trim()
            );
            
            JOptionPane.showMessageDialog(this, "Peça cadastrada com sucesso: " + salva.getNomeDaPeca());
            navegarPara(new servicoPecas2());
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro ao cadastrar peça", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_bntSalvarActionPerformed

    private void txtDescricaoPecaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDescricaoPecaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDescricaoPecaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bntSalvar;
    private javax.swing.JButton bntVoltar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lblDescricaoPeca;
    private javax.swing.JLabel lblNomePeca;
    private javax.swing.JLabel lblNovaPeca;
    private javax.swing.JLabel lblServicosPecas;
    private javax.swing.JLabel lblValorUnitario;
    private javax.swing.JTextField txtDescricaoPeca;
    private javax.swing.JTextField txtNomePeca;
    private javax.swing.JTextField txtValorUnitario;
    // End of variables declaration//GEN-END:variables
}
