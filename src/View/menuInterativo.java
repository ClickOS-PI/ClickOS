package View;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JPanel;

public class menuInterativo extends javax.swing.JPanel {

    private static final Color COR_BOTAO_PADRAO = new Color(38, 62, 98);
    private static final Color COR_BOTAO_ATIVO = new Color(20, 45, 90);

    private static final int LARGURA_BASE_TELA = 1361;
    private static final int ALTURA_BASE_TELA = 1361;

    public menuInterativo() {
        initComponents();

        limpoPanel.setBackground(new Color(241, 244, 248));
        limpoPanel.setLayout(null);
        limpoPanel.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                posicionarTelaAtual();
            }
        });

        btnPainel.addActionListener(evt -> {
            destacarBotao(btnPainel);
            mostrarTela(new painelAtendimento());
        });

        destacarBotao(btnPainel);
        mostrarTela(new painelAtendimento());
    }

    private void destacarBotao(JButton ativo) {
        JButton[] botoes = {btnPainel, btnOrdensDeServico, btnClientes, btnEquipamentos, btnServicosPecas, btnTecnicos};

        for (JButton btn : botoes) {
            if (btn == ativo) {
                btn.setBackground(COR_BOTAO_ATIVO);
            } else {
                btn.setBackground(COR_BOTAO_PADRAO);
            }
        }
    }

    public void mostrarTela(javax.swing.JPanel tela) {
        limpoPanel.removeAll();
        limpoPanel.add(tela);
        posicionarTelaAtual();
        limpoPanel.revalidate();
        limpoPanel.repaint();
    }

    private void posicionarTelaAtual() {
        if (limpoPanel.getComponentCount() == 0) {
            return;
        }
        java.awt.Component tela = limpoPanel.getComponent(0);
        int x = Math.max(0, (limpoPanel.getWidth() - LARGURA_BASE_TELA) / 2);
        int altura = Math.max(limpoPanel.getHeight(), ALTURA_BASE_TELA);
        tela.setBounds(x, 0, LARGURA_BASE_TELA, altura);
        tela.revalidate();
    }

    public void trocarTela(JPanel tela) {
        mostrarTela(tela);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        menuPanel = new javax.swing.JPanel();
        btnPainel = new javax.swing.JButton();
        btnOrdensDeServico = new javax.swing.JButton();
        btnClientes = new javax.swing.JButton();
        btnEquipamentos = new javax.swing.JButton();
        btnServicosPecas = new javax.swing.JButton();
        btnTecnicos = new javax.swing.JButton();
        limpoPanel = new javax.swing.JPanel();

        setBackground(new java.awt.Color(38, 62, 98));
        setToolTipText("menu interativo");

        menuPanel.setBackground(new java.awt.Color(5, 28, 73));

        btnPainel.setBackground(new java.awt.Color(38, 62, 98));
        btnPainel.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnPainel.setForeground(new java.awt.Color(255, 255, 255));
        btnPainel.setText("  Painel");
        btnPainel.setBorder(null);
        btnPainel.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnPainel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        btnOrdensDeServico.setBackground(new java.awt.Color(38, 62, 98));
        btnOrdensDeServico.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnOrdensDeServico.setForeground(new java.awt.Color(255, 255, 255));
        btnOrdensDeServico.setText("  Ordens de Serviço");
        btnOrdensDeServico.setBorder(null);
        btnOrdensDeServico.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnOrdensDeServico.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnOrdensDeServico.addActionListener(this::btnOrdensDeServicoActionPerformed);

        btnClientes.setBackground(new java.awt.Color(38, 62, 98));
        btnClientes.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnClientes.setForeground(new java.awt.Color(255, 255, 255));
        btnClientes.setText("  Clientes");
        btnClientes.setBorder(null);
        btnClientes.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnClientes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnClientes.addActionListener(this::btnClientesActionPerformed);

        btnEquipamentos.setBackground(new java.awt.Color(38, 62, 98));
        btnEquipamentos.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnEquipamentos.setForeground(new java.awt.Color(255, 255, 255));
        btnEquipamentos.setText("  Equipamentos");
        btnEquipamentos.setBorder(null);
        btnEquipamentos.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnEquipamentos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnEquipamentos.addActionListener(this::btnEquipamentosActionPerformed);

        btnServicosPecas.setBackground(new java.awt.Color(38, 62, 98));
        btnServicosPecas.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnServicosPecas.setForeground(new java.awt.Color(255, 255, 255));
        btnServicosPecas.setText("  Serviços e peças");
        btnServicosPecas.setBorder(null);
        btnServicosPecas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnServicosPecas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnServicosPecas.addActionListener(this::btnServicosPecasActionPerformed);

        btnTecnicos.setBackground(new java.awt.Color(38, 62, 98));
        btnTecnicos.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnTecnicos.setForeground(new java.awt.Color(255, 255, 255));
        btnTecnicos.setText("  Técnicos");
        btnTecnicos.setBorder(null);
        btnTecnicos.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnTecnicos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnTecnicos.addActionListener(this::btnTecnicosActionPerformed);

        javax.swing.GroupLayout menuPanelLayout = new javax.swing.GroupLayout(menuPanel);
        menuPanel.setLayout(menuPanelLayout);
        menuPanelLayout.setHorizontalGroup(
            menuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuPanelLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(menuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnTecnicos, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnServicosPecas, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEquipamentos, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnOrdensDeServico, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPainel, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        menuPanelLayout.setVerticalGroup(
            menuPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuPanelLayout.createSequentialGroup()
                .addGap(120, 120, 120)
                .addComponent(btnPainel, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(btnOrdensDeServico, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btnClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(btnEquipamentos, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(btnServicosPecas, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(btnTecnicos, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(597, Short.MAX_VALUE))
        );

        limpoPanel.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout limpoPanelLayout = new javax.swing.GroupLayout(limpoPanel);
        limpoPanel.setLayout(limpoPanelLayout);
        limpoPanelLayout.setHorizontalGroup(
            limpoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1393, Short.MAX_VALUE)
        );
        limpoPanelLayout.setVerticalGroup(
            limpoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(menuPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(limpoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menuPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(limpoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnOrdensDeServicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdensDeServicoActionPerformed
        destacarBotao(btnOrdensDeServico);
        mostrarTela(new ordemServico());
    }//GEN-LAST:event_btnOrdensDeServicoActionPerformed

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        destacarBotao(btnClientes);
        mostrarTela(new cliente());
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnEquipamentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEquipamentosActionPerformed
        destacarBotao(btnEquipamentos);
        mostrarTela(new equipamentos());
    }//GEN-LAST:event_btnEquipamentosActionPerformed

    private void btnServicosPecasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServicosPecasActionPerformed
        destacarBotao(btnServicosPecas);
        mostrarTela(new servicoPecas());
    }//GEN-LAST:event_btnServicosPecasActionPerformed

    private void btnTecnicosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTecnicosActionPerformed
        destacarBotao(btnTecnicos);
        mostrarTela(new tecnicos());
    }//GEN-LAST:event_btnTecnicosActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnEquipamentos;
    private javax.swing.JButton btnOrdensDeServico;
    private javax.swing.JButton btnPainel;
    private javax.swing.JButton btnServicosPecas;
    private javax.swing.JButton btnTecnicos;
    private javax.swing.JPanel limpoPanel;
    private javax.swing.JPanel menuPanel;
    // End of variables declaration//GEN-END:variables
}
