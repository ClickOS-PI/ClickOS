package View;

import Controller.TecnicoController;
import Model.Tecnico;
import Persistence.TecnicoDAO;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class tecnicos extends javax.swing.JPanel {

    private final TecnicoController tecnicoController = new TecnicoController(new TecnicoDAO());

    private List<Tecnico> listaTecnicos = new ArrayList<>();

    public tecnicos() {
        initComponents();
        buttonGroup1.clearSelection();

        carregarTecnicos("");
    }

    private void carregarTecnicos(String termo) {
        try {
            listaTecnicos = tecnicoController.buscar(termo);

            DefaultTableModel model = new DefaultTableModel(
                    new String[]{"Nome", "Função"}, 0
            ) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            for (Tecnico tecnico : listaTecnicos) {
                String cargo;
                if (tecnico.getCargo() != null && !tecnico.getCargo().trim().isEmpty()) {
                    cargo = tecnico.getCargo();
                } else {
                    cargo = "--";
                }

                model.addRow(new Object[]{tecnico.getNomeCompleto(), cargo});
            }

            tblBuscaTecnico.setModel(model);
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar técnicos: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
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
        lblNomeTecnico = new javax.swing.JLabel();
        btnEditarTecnico = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBuscaTecnico = new javax.swing.JTable();
        btnBuscar = new javax.swing.JButton();
        txtBuscaTecnico = new javax.swing.JTextField();
        jPanel8 = new javax.swing.JPanel();
        lblTecnicos = new javax.swing.JLabel();
        lblTecnicos2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        btnNovoTecnico = new javax.swing.JButton();

        setToolTipText("Equipamentos");

        jPanel1.setToolTipText("Cliente");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblNomeTecnico.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNomeTecnico.setForeground(new java.awt.Color(66, 72, 79));
        lblNomeTecnico.setText("Nome do técnico");

        btnEditarTecnico.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnEditarTecnico.setForeground(new java.awt.Color(66, 72, 79));
        btnEditarTecnico.setText("Editar técnico");
        btnEditarTecnico.addActionListener(this::btnEditarTecnicoActionPerformed);

        tblBuscaTecnico.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblBuscaTecnico.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        tblBuscaTecnico.setForeground(new java.awt.Color(66, 72, 79));
        tblBuscaTecnico.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null}
            },
            new String [] {
                "Nome", "Função"
            }
        ));
        tblBuscaTecnico.setRowHeight(30);
        jScrollPane1.setViewportView(tblBuscaTecnico);

        btnBuscar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(5, 28, 73));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        txtBuscaTecnico.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        txtBuscaTecnico.setForeground(new java.awt.Color(5, 28, 73));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNomeTecnico)
                    .addComponent(btnEditarTecnico, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(txtBuscaTecnico, javax.swing.GroupLayout.PREFERRED_SIZE, 680, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(309, 309, 309))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1152, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 72, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(lblNomeTecnico)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtBuscaTecnico, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(230, 230, 230)
                .addComponent(btnEditarTecnico, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(209, 209, 209))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblTecnicos.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblTecnicos.setForeground(new java.awt.Color(66, 72, 79));
        lblTecnicos.setText("Técnicos");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(lblTecnicos)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTecnicos)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lblTecnicos2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblTecnicos2.setForeground(new java.awt.Color(5, 28, 73));
        lblTecnicos2.setText("Técnicos");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(66, 72, 79));
        jLabel6.setText("Pesquise um técnico pelo nome.");

        btnNovoTecnico.setBackground(new java.awt.Color(5, 28, 73));
        btnNovoTecnico.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnNovoTecnico.setForeground(new java.awt.Color(255, 255, 255));
        btnNovoTecnico.setText("+ Novo técnico");
        btnNovoTecnico.addActionListener(this::btnNovoTecnicoActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnNovoTecnico, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblTecnicos2)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(lblTecnicos2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(btnNovoTecnico, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(430, Short.MAX_VALUE))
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

    private void btnNovoTecnicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoTecnicoActionPerformed
        navegarPara(new novoTecnico());
    }//GEN-LAST:event_btnNovoTecnicoActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        carregarTecnicos(txtBuscaTecnico.getText().trim());
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEditarTecnicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarTecnicoActionPerformed
        int linha = tblBuscaTecnico.getSelectedRow();
        
        if (linha < 0 || linha >= listaTecnicos.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um técnico na tabela para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        navegarPara(new editarTecnico(listaTecnicos.get(linha)));
    }//GEN-LAST:event_btnEditarTecnicoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditarTecnico;
    private javax.swing.JButton btnNovoTecnico;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNomeTecnico;
    private javax.swing.JLabel lblTecnicos;
    private javax.swing.JLabel lblTecnicos2;
    private javax.swing.JTable tblBuscaTecnico;
    private javax.swing.JTextField txtBuscaTecnico;
    // End of variables declaration//GEN-END:variables
}
