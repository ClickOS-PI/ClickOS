package View;

import Controller.PecasController;
import Model.Pecas;
import Persistence.PecasDAO;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class servicoPecas2 extends javax.swing.JPanel {

    private final PecasController pecasController = new PecasController(new PecasDAO());
    private List<Pecas> listaPecas = new ArrayList<>();

    public servicoPecas2() {
        initComponents();
        buttonGroup1.clearSelection();

        carregarPecas("");
    }

    private void carregarPecas(String termo) {
        try {
            listaPecas = pecasController.buscar(termo);

            DefaultTableModel model = new DefaultTableModel(
                    new String[]{"Peça", "Descrição", "Código"}, 0
            ) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            for (Pecas peca : listaPecas) {
                String descricao;
                if (peca.getDescricaoPeca() != null && !peca.getDescricaoPeca().trim().isEmpty()) {
                    descricao = peca.getDescricaoPeca();
                } else {
                    descricao = "--";
                }

                model.addRow(new Object[]{
                    peca.getNomeDaPeca(),
                    descricao,
                    peca.getCodigoFormatado()
                });
            }

            tblBuscarNomePeca.setModel(model);
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar peças: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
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
        lblNomePeca = new javax.swing.JLabel();
        btnEditarPeca = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBuscarNomePeca = new javax.swing.JTable();
        btnPecas = new javax.swing.JButton();
        btnServicos = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnNovaPeca = new javax.swing.JButton();
        txtNomePeca = new javax.swing.JTextField();
        jPanel8 = new javax.swing.JPanel();
        lblServicosPecas = new javax.swing.JLabel();
        lblServicoPecas2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setToolTipText("Serviços e Peças");

        jPanel1.setToolTipText("Cliente");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblNomePeca.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNomePeca.setForeground(new java.awt.Color(66, 72, 79));
        lblNomePeca.setText("Nome da peça");

        btnEditarPeca.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnEditarPeca.setForeground(new java.awt.Color(66, 72, 79));
        btnEditarPeca.setText("Editar peça");
        btnEditarPeca.addActionListener(this::btnEditarPecaActionPerformed);

        tblBuscarNomePeca.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblBuscarNomePeca.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        tblBuscarNomePeca.setForeground(new java.awt.Color(66, 72, 79));
        tblBuscarNomePeca.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Peça", "Descrição", "Código"
            }
        ));
        tblBuscarNomePeca.setRowHeight(30);
        jScrollPane1.setViewportView(tblBuscarNomePeca);

        btnPecas.setBackground(new java.awt.Color(5, 28, 73));
        btnPecas.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnPecas.setForeground(new java.awt.Color(255, 255, 255));
        btnPecas.setText("Peças");
        btnPecas.addActionListener(this::btnPecasActionPerformed);

        btnServicos.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnServicos.setForeground(new java.awt.Color(5, 28, 73));
        btnServicos.setText("Serviços");
        btnServicos.addActionListener(this::btnServicosActionPerformed);

        btnBuscar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(5, 28, 73));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnNovaPeca.setBackground(new java.awt.Color(5, 28, 73));
        btnNovaPeca.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnNovaPeca.setForeground(new java.awt.Color(255, 255, 255));
        btnNovaPeca.setText("+ Nova peça");
        btnNovaPeca.addActionListener(this::btnNovaPecaActionPerformed);

        txtNomePeca.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        txtNomePeca.setForeground(new java.awt.Color(5, 28, 73));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNomePeca)
                    .addComponent(btnEditarPeca, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(txtNomePeca, javax.swing.GroupLayout.PREFERRED_SIZE, 680, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(174, 174, 174)
                            .addComponent(btnNovaPeca, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1152, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnServicos)
                        .addGap(29, 29, 29)
                        .addComponent(btnPecas, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 72, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnServicos, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPecas, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblNomePeca)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNomePeca, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnNovaPeca, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(230, 230, 230)
                .addComponent(btnEditarPeca, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(209, 209, 209))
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
                .addGap(34, 34, 34)
                .addComponent(lblServicosPecas)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblServicosPecas)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lblServicoPecas2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblServicoPecas2.setForeground(new java.awt.Color(5, 28, 73));
        lblServicoPecas2.setText("Serviços e peças");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(66, 72, 79));
        jLabel6.setText("Consulte o catálogo de manutenção para usar nos registros de serviço.");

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
                    .addComponent(lblServicoPecas2)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(lblServicoPecas2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addGap(41, 41, 41)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(443, Short.MAX_VALUE))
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

    private void btnNovaPecaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovaPecaActionPerformed
        navegarPara(new novaPeca());
    }//GEN-LAST:event_btnNovaPecaActionPerformed

    private void btnPecasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPecasActionPerformed
        carregarPecas("");
    }//GEN-LAST:event_btnPecasActionPerformed

    private void btnServicosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServicosActionPerformed
        navegarPara(new servicoPecas());
    }//GEN-LAST:event_btnServicosActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        carregarPecas(txtNomePeca.getText().trim());
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEditarPecaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarPecaActionPerformed
        int linha = tblBuscarNomePeca.getSelectedRow();
        
        if (linha < 0 || linha >= listaPecas.size()) {
            JOptionPane.showMessageDialog(this, "Selecione uma peça na tabela para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        navegarPara(new editarPeca(listaPecas.get(linha)));
    }//GEN-LAST:event_btnEditarPecaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditarPeca;
    private javax.swing.JButton btnNovaPeca;
    private javax.swing.JButton btnPecas;
    private javax.swing.JButton btnServicos;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNomePeca;
    private javax.swing.JLabel lblServicoPecas2;
    private javax.swing.JLabel lblServicosPecas;
    private javax.swing.JTable tblBuscarNomePeca;
    private javax.swing.JTextField txtNomePeca;
    // End of variables declaration//GEN-END:variables
}
