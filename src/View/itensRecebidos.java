package View;

import java.awt.Container;
import java.awt.Window;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class itensRecebidos extends javax.swing.JPanel {

    private String itensSelecionados = "";
    private Consumer<String> onAplicar;

    public itensRecebidos() {
        initComponents();
        buttonGroup1.clearSelection();

        btnCancelar.addActionListener(evt -> fecharOuVoltar());
    }

    public itensRecebidos(Consumer<String> onAplicar) {
        this.onAplicar = onAplicar;

        initComponents();
        buttonGroup1.clearSelection();

        btnCancelar.addActionListener(evt -> fecharOuVoltar());
    }

    public String getItensSelecionados() {
        return itensSelecionados;
    }

    private void desmarcarNenhumItem() {
        if (rdbCarregador.isSelected() || rdbCaboHDMI.isSelected() || rdbAdaptador.isSelected()) {
            rdbNenhumItemRecebido.setSelected(false);
            txtOutroRegistro.setEnabled(true);
        }
    }

    private void fecharOuVoltar() {
        Window janela = SwingUtilities.getWindowAncestor(this);
        if (janela instanceof JDialog) {
            janela.dispose();
            return;
        }

        Container pai = SwingUtilities.getAncestorOfClass(menuInterativo.class, this);
        if (pai instanceof menuInterativo) {
            ((menuInterativo) pai).mostrarTela(new novaOrdemServico());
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
        lblItensRecebidos = new javax.swing.JLabel();
        txtOutroRegistro = new javax.swing.JTextField();
        btnCancelar = new javax.swing.JButton();
        btnAplicar = new javax.swing.JButton();
        rdbCarregador = new javax.swing.JRadioButton();
        rdbCaboHDMI = new javax.swing.JRadioButton();
        rdbAdaptador = new javax.swing.JRadioButton();
        lblOutroRegistro = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        rdbNenhumItemRecebido = new javax.swing.JRadioButton();
        jPanel8 = new javax.swing.JPanel();
        lblOrdensDeServico_NovaOS = new javax.swing.JLabel();

        setToolTipText("Itens Recebidos");

        jPanel1.setToolTipText("Painel de Atendimento");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        jLabel3.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(66, 72, 79));
        jLabel3.setText("Selecione todas as opções aplicáveis.");

        lblItensRecebidos.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblItensRecebidos.setForeground(new java.awt.Color(5, 28, 73));
        lblItensRecebidos.setText("Itens recebidos");

        txtOutroRegistro.setBackground(new java.awt.Color(255, 255, 255));
        txtOutroRegistro.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        txtOutroRegistro.setForeground(new java.awt.Color(0, 0, 0));
        txtOutroRegistro.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnCancelar.setForeground(new java.awt.Color(66, 72, 79));
        btnCancelar.setText("Cancelar");
        btnCancelar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnAplicar.setBackground(new java.awt.Color(5, 28, 73));
        btnAplicar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnAplicar.setForeground(new java.awt.Color(255, 255, 255));
        btnAplicar.setText("Aplicar");
        btnAplicar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnAplicar.addActionListener(this::btnAplicarActionPerformed);

        rdbCarregador.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        rdbCarregador.setForeground(new java.awt.Color(5, 28, 73));
        rdbCarregador.setText("Carregador");
        rdbCarregador.addActionListener(this::rdbCarregadorActionPerformed);

        rdbCaboHDMI.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        rdbCaboHDMI.setForeground(new java.awt.Color(5, 28, 73));
        rdbCaboHDMI.setText("Cabo HDMI");
        rdbCaboHDMI.addActionListener(this::rdbCaboHDMIActionPerformed);

        rdbAdaptador.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        rdbAdaptador.setForeground(new java.awt.Color(5, 28, 73));
        rdbAdaptador.setText("Adaptador");
        rdbAdaptador.addActionListener(this::rdbAdaptadorActionPerformed);

        lblOutroRegistro.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblOutroRegistro.setForeground(new java.awt.Color(66, 72, 79));
        lblOutroRegistro.setText("Outro registro");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(66, 72, 79));
        jLabel5.setText("Descreva uma avaria que não aparece na lista.");

        rdbNenhumItemRecebido.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        rdbNenhumItemRecebido.setForeground(new java.awt.Color(5, 28, 73));
        rdbNenhumItemRecebido.setText("Nenhum item recebido");
        rdbNenhumItemRecebido.addActionListener(this::rdbNenhumItemRecebidoActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(btnAplicar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(lblItensRecebidos))
                        .addContainerGap(591, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(txtOutroRegistro)
                        .addGap(55, 55, 55))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(rdbNenhumItemRecebido)
                            .addComponent(jLabel5)
                            .addComponent(lblOutroRegistro)
                            .addComponent(rdbAdaptador)
                            .addComponent(rdbCaboHDMI)
                            .addComponent(rdbCarregador))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(lblItensRecebidos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rdbCarregador)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rdbCaboHDMI)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rdbAdaptador)
                .addGap(18, 18, 18)
                .addComponent(lblOutroRegistro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtOutroRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdbNenhumItemRecebido)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 153, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAplicar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(69, 69, 69))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblOrdensDeServico_NovaOS.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblOrdensDeServico_NovaOS.setForeground(new java.awt.Color(66, 72, 79));
        lblOrdensDeServico_NovaOS.setText("Ordens de serviço / Nova OS");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblOrdensDeServico_NovaOS)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblOrdensDeServico_NovaOS)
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
                .addContainerGap(646, Short.MAX_VALUE))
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

    private void btnAplicarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAplicarActionPerformed
        List<String> selecionados = new ArrayList<>();

        if (rdbNenhumItemRecebido.isSelected()) {
            selecionados.add(rdbNenhumItemRecebido.getText());
        } else {
            if (rdbCarregador.isSelected()) {
                selecionados.add(rdbCarregador.getText());
            }
            if (rdbCaboHDMI.isSelected()) {
                selecionados.add(rdbCaboHDMI.getText());
            }
            if (rdbAdaptador.isSelected()) {
                selecionados.add(rdbAdaptador.getText());
            }

            String outro = txtOutroRegistro.getText().trim();
            if (!outro.isEmpty()) {
                selecionados.add(outro);
            }
        }

        if (selecionados.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione ao menos uma opção ou descreva o item recebido.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        itensSelecionados = String.join(", ", selecionados);

        if (onAplicar != null) {
            onAplicar.accept(itensSelecionados);
        }

        fecharOuVoltar();
    }//GEN-LAST:event_btnAplicarActionPerformed

    private void rdbCarregadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbCarregadorActionPerformed
        desmarcarNenhumItem();
    }//GEN-LAST:event_rdbCarregadorActionPerformed

    private void rdbCaboHDMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbCaboHDMIActionPerformed
        desmarcarNenhumItem();
    }//GEN-LAST:event_rdbCaboHDMIActionPerformed

    private void rdbAdaptadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbAdaptadorActionPerformed
        desmarcarNenhumItem();
    }//GEN-LAST:event_rdbAdaptadorActionPerformed

    private void rdbNenhumItemRecebidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbNenhumItemRecebidoActionPerformed
        desmarcarNenhumItem();
    }//GEN-LAST:event_rdbNenhumItemRecebidoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAplicar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lblItensRecebidos;
    private javax.swing.JLabel lblOrdensDeServico_NovaOS;
    private javax.swing.JLabel lblOutroRegistro;
    private javax.swing.JRadioButton rdbAdaptador;
    private javax.swing.JRadioButton rdbCaboHDMI;
    private javax.swing.JRadioButton rdbCarregador;
    private javax.swing.JRadioButton rdbNenhumItemRecebido;
    private javax.swing.JTextField txtOutroRegistro;
    // End of variables declaration//GEN-END:variables
}
