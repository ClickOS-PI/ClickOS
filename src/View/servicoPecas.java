package View;

import Controller.ServicosController;
import Model.Servicos;
import Persistence.ServicosDAO;
import java.awt.Container;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class servicoPecas extends javax.swing.JPanel {

    private final ServicosController servicosController = new ServicosController(new ServicosDAO());
    private List<Servicos> listaServicos = new ArrayList<>();

    public servicoPecas() {
        initComponents();
        buttonGroup1.clearSelection();
        carregarServicos("");
    }

    private void carregarServicos(String termo) {
        try {
            listaServicos = servicosController.buscar(termo);
            NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

            DefaultTableModel model = new DefaultTableModel(
                    new String[]{"Serviço", "Valor do serviço", "Código"}, 0
            ) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            for (Servicos servico : listaServicos) {
                model.addRow(new Object[]{
                    servico.getDescricaoDoServico(),
                    moeda.format(servico.getValorServico()),
                    servico.getCodigoFormatado()
                });
            }

            tblBuscarDescricaoServico.setModel(model);
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar serviços: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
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
        lblDescricaoServico = new javax.swing.JLabel();
        btnEditarServico = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBuscarDescricaoServico = new javax.swing.JTable();
        btnServicos = new javax.swing.JButton();
        btnPecas = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnNovoServico = new javax.swing.JButton();
        txtDescricaoServico = new javax.swing.JTextField();
        jPanel8 = new javax.swing.JPanel();
        lblServicosPecas = new javax.swing.JLabel();
        lblServicosPecas2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setToolTipText("Serviços e Peças");

        jPanel1.setToolTipText("Cliente");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblDescricaoServico.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblDescricaoServico.setForeground(new java.awt.Color(66, 72, 79));
        lblDescricaoServico.setText("Descrição do serviço");

        btnEditarServico.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnEditarServico.setForeground(new java.awt.Color(66, 72, 79));
        btnEditarServico.setText("Editar serviço");
        btnEditarServico.addActionListener(this::btnEditarServicoActionPerformed);

        tblBuscarDescricaoServico.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblBuscarDescricaoServico.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        tblBuscarDescricaoServico.setForeground(new java.awt.Color(66, 72, 79));
        tblBuscarDescricaoServico.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Serviço", "Valor do serviço", "Código"
            }
        ));
        tblBuscarDescricaoServico.setRowHeight(30);
        jScrollPane1.setViewportView(tblBuscarDescricaoServico);

        btnServicos.setBackground(new java.awt.Color(5, 28, 73));
        btnServicos.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnServicos.setForeground(new java.awt.Color(255, 255, 255));
        btnServicos.setText("Serviços");
        btnServicos.addActionListener(this::btnServicosActionPerformed);

        btnPecas.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnPecas.setForeground(new java.awt.Color(5, 28, 73));
        btnPecas.setText("Peças");
        btnPecas.addActionListener(this::btnPecasActionPerformed);

        btnBuscar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(5, 28, 73));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnNovoServico.setBackground(new java.awt.Color(5, 28, 73));
        btnNovoServico.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnNovoServico.setForeground(new java.awt.Color(255, 255, 255));
        btnNovoServico.setText("+ Novo serviço");
        btnNovoServico.addActionListener(this::btnNovoServicoActionPerformed);

        txtDescricaoServico.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        txtDescricaoServico.setForeground(new java.awt.Color(5, 28, 73));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDescricaoServico)
                    .addComponent(btnEditarServico, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnServicos)
                        .addGap(29, 29, 29)
                        .addComponent(btnPecas, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(txtDescricaoServico, javax.swing.GroupLayout.PREFERRED_SIZE, 680, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(191, 191, 191)
                            .addComponent(btnNovoServico))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1152, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                .addComponent(lblDescricaoServico)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDescricaoServico, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnNovoServico, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(230, 230, 230)
                .addComponent(btnEditarServico, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        lblServicosPecas2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblServicosPecas2.setForeground(new java.awt.Color(5, 28, 73));
        lblServicosPecas2.setText("Serviços e peças");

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
                    .addComponent(lblServicosPecas2)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(lblServicosPecas2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addGap(41, 41, 41)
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

    private void btnNovoServicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoServicoActionPerformed
        navegarPara(new novoCatalogo());
    }//GEN-LAST:event_btnNovoServicoActionPerformed

    private void btnServicosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServicosActionPerformed
        carregarServicos("");
    }//GEN-LAST:event_btnServicosActionPerformed

    private void btnPecasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPecasActionPerformed
        navegarPara(new servicoPecas2());
    }//GEN-LAST:event_btnPecasActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        carregarServicos(txtDescricaoServico.getText().trim());
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEditarServicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarServicoActionPerformed
        int linha = tblBuscarDescricaoServico.getSelectedRow();
        
        if (linha < 0 || linha >= listaServicos.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um serviço na tabela para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        navegarPara(new editarCatalogo(listaServicos.get(linha)));
    }//GEN-LAST:event_btnEditarServicoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditarServico;
    private javax.swing.JButton btnNovoServico;
    private javax.swing.JButton btnPecas;
    private javax.swing.JButton btnServicos;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDescricaoServico;
    private javax.swing.JLabel lblServicosPecas;
    private javax.swing.JLabel lblServicosPecas2;
    private javax.swing.JTable tblBuscarDescricaoServico;
    private javax.swing.JTextField txtDescricaoServico;
    // End of variables declaration//GEN-END:variables
}
