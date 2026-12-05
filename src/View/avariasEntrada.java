package View;

import java.awt.Container;
import java.awt.Window;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class avariasEntrada extends javax.swing.JPanel {

    private String avariasSelecionadas = "";
    private Consumer<String> onAplicar;

    public avariasEntrada() {
        initComponents();
        buttonGroup1.clearSelection();
        configurarEventos();
    }

    public avariasEntrada(Consumer<String> onAplicar) {
        this.onAplicar = onAplicar;

        initComponents();
        buttonGroup1.clearSelection();
        configurarEventos();
    }

    public String getAvariasSelecionadas() {
        return avariasSelecionadas;
    }

    private void configurarEventos() {
        rdbNenhumaAvariaObservada.addActionListener(evt -> {
            if (rdbNenhumaAvariaObservada.isSelected()) {
                rdbCarcacaRiscada.setSelected(false);
                rdbTelaTrincada.setSelected(false);
                rdbConectorDanificado.setSelected(false);

                txtOutroRegistro.setText("");
                txtOutroRegistro.setEnabled(false);
            } else {
                txtOutroRegistro.setEnabled(true);
            }
        });

        java.awt.event.ActionListener desmarcarNenhuma = evt -> {
            if (rdbCarcacaRiscada.isSelected() || rdbTelaTrincada.isSelected() || rdbConectorDanificado.isSelected()) {
                rdbNenhumaAvariaObservada.setSelected(false);

                txtOutroRegistro.setEnabled(true);
            }
        };

        rdbCarcacaRiscada.addActionListener(desmarcarNenhuma);
        rdbTelaTrincada.addActionListener(desmarcarNenhuma);
        rdbConectorDanificado.addActionListener(desmarcarNenhuma);

        btnCancelar.addActionListener(evt -> fecharOuVoltar());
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
        lblSelecioneTodasAsOpcoesAplicaveis = new javax.swing.JLabel();
        lblAvariasNaEntrada = new javax.swing.JLabel();
        txtOutroRegistro = new javax.swing.JTextField();
        btnCancelar = new javax.swing.JButton();
        btnAplicar = new javax.swing.JButton();
        rdbCarcacaRiscada = new javax.swing.JRadioButton();
        rdbTelaTrincada = new javax.swing.JRadioButton();
        rdbConectorDanificado = new javax.swing.JRadioButton();
        lblOutroRegistro = new javax.swing.JLabel();
        lblDescreveUmaAvariaQueNãoApareceNaLista = new javax.swing.JLabel();
        rdbNenhumaAvariaObservada = new javax.swing.JRadioButton();
        jPanel8 = new javax.swing.JPanel();
        lblOrdensDeServico_NovaOS = new javax.swing.JLabel();

        setToolTipText("Avarias de Entrada");

        jPanel1.setToolTipText("Painel de Atendimento");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblSelecioneTodasAsOpcoesAplicaveis.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblSelecioneTodasAsOpcoesAplicaveis.setForeground(new java.awt.Color(66, 72, 79));
        lblSelecioneTodasAsOpcoesAplicaveis.setText("Selecione todas as opções aplicáveis.");

        lblAvariasNaEntrada.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblAvariasNaEntrada.setForeground(new java.awt.Color(5, 28, 73));
        lblAvariasNaEntrada.setText("Avarias na entrada");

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

        rdbCarcacaRiscada.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        rdbCarcacaRiscada.setForeground(new java.awt.Color(5, 28, 73));
        rdbCarcacaRiscada.setText("Carcaça riscada");

        rdbTelaTrincada.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        rdbTelaTrincada.setForeground(new java.awt.Color(5, 28, 73));
        rdbTelaTrincada.setText("Tela trincada");

        rdbConectorDanificado.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        rdbConectorDanificado.setForeground(new java.awt.Color(5, 28, 73));
        rdbConectorDanificado.setText("Conector danificado");

        lblOutroRegistro.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblOutroRegistro.setForeground(new java.awt.Color(66, 72, 79));
        lblOutroRegistro.setText("Outro registro");

        lblDescreveUmaAvariaQueNãoApareceNaLista.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDescreveUmaAvariaQueNãoApareceNaLista.setForeground(new java.awt.Color(66, 72, 79));
        lblDescreveUmaAvariaQueNãoApareceNaLista.setText("Descreva uma avaria que não aparece na lista.");

        rdbNenhumaAvariaObservada.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        rdbNenhumaAvariaObservada.setForeground(new java.awt.Color(5, 28, 73));
        rdbNenhumaAvariaObservada.setText("Nenhuma avaria observada");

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
                            .addComponent(lblSelecioneTodasAsOpcoesAplicaveis)
                            .addComponent(lblAvariasNaEntrada))
                        .addContainerGap(591, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(txtOutroRegistro)
                        .addGap(55, 55, 55))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(rdbNenhumaAvariaObservada)
                            .addComponent(lblDescreveUmaAvariaQueNãoApareceNaLista)
                            .addComponent(lblOutroRegistro)
                            .addComponent(rdbConectorDanificado)
                            .addComponent(rdbTelaTrincada)
                            .addComponent(rdbCarcacaRiscada))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(lblAvariasNaEntrada)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblSelecioneTodasAsOpcoesAplicaveis)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rdbCarcacaRiscada)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rdbTelaTrincada)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rdbConectorDanificado)
                .addGap(18, 18, 18)
                .addComponent(lblOutroRegistro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtOutroRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescreveUmaAvariaQueNãoApareceNaLista)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rdbNenhumaAvariaObservada)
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
        List<String> selecionadas = new ArrayList<>();

        if (rdbNenhumaAvariaObservada.isSelected()) {
            selecionadas.add(rdbNenhumaAvariaObservada.getText());
        } else {
            if (rdbCarcacaRiscada.isSelected()) {
                selecionadas.add(rdbCarcacaRiscada.getText());
            }
            
            if (rdbTelaTrincada.isSelected()) {
                selecionadas.add(rdbTelaTrincada.getText());
            }
            
            if (rdbConectorDanificado.isSelected()) {
                selecionadas.add(rdbConectorDanificado.getText());
            }

            String outro = txtOutroRegistro.getText().trim();
            
            if (!outro.isEmpty()) {
                selecionadas.add(outro);
            }
        }

        if (selecionadas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione ao menos uma opção ou descreva a avaria.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        avariasSelecionadas = String.join(", ", selecionadas);

        if (onAplicar != null) {
            onAplicar.accept(avariasSelecionadas);
        }

        fecharOuVoltar();
    }//GEN-LAST:event_btnAplicarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAplicar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lblAvariasNaEntrada;
    private javax.swing.JLabel lblDescreveUmaAvariaQueNãoApareceNaLista;
    private javax.swing.JLabel lblOrdensDeServico_NovaOS;
    private javax.swing.JLabel lblOutroRegistro;
    private javax.swing.JLabel lblSelecioneTodasAsOpcoesAplicaveis;
    private javax.swing.JRadioButton rdbCarcacaRiscada;
    private javax.swing.JRadioButton rdbConectorDanificado;
    private javax.swing.JRadioButton rdbNenhumaAvariaObservada;
    private javax.swing.JRadioButton rdbTelaTrincada;
    private javax.swing.JTextField txtOutroRegistro;
    // End of variables declaration//GEN-END:variables
}
