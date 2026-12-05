package View;

import Controller.OrdemServicoController;
import Model.OrdemServico;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Window;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class concluirOs extends javax.swing.JPanel {

    private OrdemServico osAtual;
    private OrdemServicoController osController;
    private boolean concluida = false;

    public concluirOs() {
        initComponents();
    }

    public concluirOs(OrdemServico os, OrdemServicoController osController) {
        this.osAtual = os;
        this.osController = osController;

        initComponents();
        configurarComoPopup();
        carregarDados();
    }

    public boolean isConcluida() {
        return concluida;
    }

    private void configurarComoPopup() {
        removeAll();
        setLayout(new BorderLayout());
        add(jPanel8, BorderLayout.NORTH);
        add(jPanel3, BorderLayout.CENTER);
        setPreferredSize(new Dimension(960, 470));
    }

    private void carregarDados() {
        if (osAtual == null) {
            return;
        }

        String numero = osAtual.getNumeroFormatado();
        String nomeCliente = "";

        if (osAtual.getCliente() != null) {
            nomeCliente = osAtual.getCliente().getNomeExibicao();
        } else {
            nomeCliente = "Cliente";
        }

        lblNumeroOS.setText(numero);
        lblNumeroOS2.setText(numero);
        lblTextoInformativo.setText("O atendimento de " + nomeCliente + " passará para o status Concluída.");
    }

    private void fecharPopup() {
        Window janela = SwingUtilities.getWindowAncestor(this);
        if (janela != null) {
            janela.dispose();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        btnVoltar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        lblNumeroOS2 = new javax.swing.JLabel();
        lblTextoInformativo = new javax.swing.JLabel();
        btnConcluirOS = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        lblOrdensDeServico = new javax.swing.JLabel();
        lblNumeroOS = new javax.swing.JLabel();

        setToolTipText("Concluir OS");

        jPanel1.setToolTipText("Painel de Atendimento");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        btnVoltar.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(5, 28, 73));
        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(66, 72, 79));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setText("Concluir a OS");

        lblNumeroOS2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblNumeroOS2.setForeground(new java.awt.Color(66, 72, 79));
        lblNumeroOS2.setText("Aqui será o numero da OS");

        lblTextoInformativo.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        lblTextoInformativo.setForeground(new java.awt.Color(66, 72, 79));
        lblTextoInformativo.setText("O atendimento de Marina Lopes passará para o status Concluída.");

        btnConcluirOS.setBackground(new java.awt.Color(5, 28, 73));
        btnConcluirOS.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnConcluirOS.setForeground(new java.awt.Color(255, 255, 255));
        btnConcluirOS.setText("Concluir OS");
        btnConcluirOS.addActionListener(this::btnConcluirOSActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTextoInformativo)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNumeroOS2, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 422, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(205, 205, 205))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                    .addContainerGap(765, Short.MAX_VALUE)
                    .addComponent(btnConcluirOS, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(36, 36, 36)))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(lblNumeroOS2))
                .addGap(18, 18, 18)
                .addComponent(lblTextoInformativo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 181, Short.MAX_VALUE)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(61, 61, 61))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                    .addContainerGap(297, Short.MAX_VALUE)
                    .addComponent(btnConcluirOS, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(59, 59, 59)))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblOrdensDeServico.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblOrdensDeServico.setForeground(new java.awt.Color(66, 72, 79));
        lblOrdensDeServico.setText("Ordens de serviço  / OS");

        lblNumeroOS.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNumeroOS.setForeground(new java.awt.Color(66, 72, 79));
        lblNumeroOS.setText("Aqui será o numero da OS");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblOrdensDeServico)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblNumeroOS, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOrdensDeServico)
                    .addComponent(lblNumeroOS))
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
                .addGap(215, 215, 215)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(216, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(809, Short.MAX_VALUE))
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

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        fecharPopup();
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnConcluirOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConcluirOSActionPerformed
        if (osAtual == null || osController == null) {
            JOptionPane.showMessageDialog(this, "Nenhuma OS selecionada.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            osController.concluir(osAtual);
            concluida = true;
            
            JOptionPane.showMessageDialog(this, "OS " + osAtual.getNumeroFormatado() + " concluída com sucesso!");
            fecharPopup();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro ao concluir OS", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnConcluirOSActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConcluirOS;
    private javax.swing.JButton btnVoltar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lblNumeroOS;
    private javax.swing.JLabel lblNumeroOS2;
    private javax.swing.JLabel lblOrdensDeServico;
    private javax.swing.JLabel lblTextoInformativo;
    // End of variables declaration//GEN-END:variables
}
