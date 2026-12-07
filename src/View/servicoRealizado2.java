package View;

import Controller.OrdemServicoController;
import Controller.PecasController;
import Model.OrdemServico;
import Model.PecaOS;
import Model.Pecas;
import Persistence.ClienteDAO;
import Persistence.EquipamentoDAO;
import Persistence.OrdemServicoDAO;
import Persistence.PecasDAO;
import java.awt.Container;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class servicoRealizado2 extends javax.swing.JPanel {

    private OrdemServico osAtual;
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
    private final OrdemServicoController osController = new OrdemServicoController(
            new OrdemServicoDAO(clienteDAO, equipamentoDAO),
            clienteDAO
    );
    private final PecasController pecasController = new PecasController(new PecasDAO());

    private List<Pecas> catalogoPecas = new ArrayList<>();

    public servicoRealizado2() {
        initComponents();
        buttonGroup1.clearSelection();
        txtResultadoAdicao.setEditable(false);

        btnVoltarOrdem.addActionListener(evt -> voltarParaOS());
        btnRemoverItemSelecionado.addActionListener(evt -> removerPecaSelecionada());
        carregarComboPecas();
    }

    public servicoRealizado2(OrdemServico os) {
        this.osAtual = os;

        initComponents();
        buttonGroup1.clearSelection();
        txtResultadoAdicao.setEditable(false);

        btnVoltarOrdem.addActionListener(evt -> voltarParaOS());
        btnRemoverItemSelecionado.addActionListener(evt -> removerPecaSelecionada());
        carregarComboPecas();
        atualizarTela();
    }

    private void carregarComboPecas() {
        try {
            catalogoPecas = pecasController.listar();

            DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
            model.addElement("Selecione uma peça...");

            for (Pecas p : catalogoPecas) {
                model.addElement(p.getNomeDaPeca());
            }

            cmbPecaDoCatalogo.setModel(model);
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar catálogo de peças: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarTela() {
        if (osAtual == null) {
            return;
        }

        lblNumeroOS.setText(osAtual.getNumeroFormatado());
        lblNumeroOS2.setText(osAtual.getNumeroFormatado());

        NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Peça utilizada", "Quantidade", "Valor (R$)"}, 0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (PecaOS peca : osAtual.getPecas()) {
            String nomePeca;
            if (peca.getPeca() != null) {
                nomePeca = peca.getPeca().getNomeDaPeca();
            } else {
                nomePeca = "--";
            }

            model.addRow(new Object[]{
                nomePeca,
                peca.getQuantidade(),
                moeda.format(peca.getSubtotal())
            });
        }

        tblPecasAdicionadas.setModel(model);

        String resumo = "Serviços " + moeda.format(osAtual.getTotalServicos())
                + " + Peças " + moeda.format(osAtual.getTotalPecas())
                + " | Total estimado " + moeda.format(osAtual.calcularTotal());
        txtResultadoAdicao.setText(resumo);

        boolean editavel = !osAtual.isConcluida();
        btnAdicionarOS.setEnabled(editavel);
        btnRemoverItemSelecionado.setEnabled(editavel);
    }

    private void voltarParaOS() {
        if (osAtual == null) {
            navegarPara(new ordemServico());
            return;
        }

        if (osAtual.isConcluida()) {
            navegarPara(new registroLocalizadoHistorico(osAtual));
        } else {
            navegarPara(new OS(osAtual));
        }
    }

    private void removerPecaSelecionada() {
        if (osAtual == null) {
            return;
        }

        int linha = tblPecasAdicionadas.getSelectedRow(); // confira o nome da sua JTable
        if (linha < 0 || linha >= osAtual.getPecas().size()) {
            JOptionPane.showMessageDialog(this, "Selecione uma peça na tabela para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            PecaOS item = osAtual.getPecas().get(linha);
            osController.removerPeca(osAtual, item);
            atualizarTela();
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro ao remover peça", JOptionPane.ERROR_MESSAGE);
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
        lblPecaDoCatalogo = new javax.swing.JLabel();
        btnRemoverItemSelecionado = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPecasAdicionadas = new javax.swing.JTable();
        btnPecas = new javax.swing.JButton();
        btnServicos = new javax.swing.JButton();
        btnAdicionarOS = new javax.swing.JButton();
        lblQuantidade = new javax.swing.JLabel();
        txtQuantidade = new javax.swing.JTextField();
        btnVoltarOrdem = new javax.swing.JButton();
        cmbPecaDoCatalogo = new javax.swing.JComboBox<>();
        txtResultadoAdicao = new javax.swing.JTextField();
        jPanel8 = new javax.swing.JPanel();
        lblOrdensDeServico_OS = new javax.swing.JLabel();
        lblNumeroOS = new javax.swing.JLabel();
        lblServicosPecasDaOS = new javax.swing.JLabel();
        lblNumeroOS2 = new javax.swing.JLabel();

        setToolTipText("Serviços e Peças");

        jPanel1.setToolTipText("Cliente");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblPecaDoCatalogo.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblPecaDoCatalogo.setForeground(new java.awt.Color(66, 72, 79));
        lblPecaDoCatalogo.setText("Peça do catálogo");

        btnRemoverItemSelecionado.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnRemoverItemSelecionado.setForeground(new java.awt.Color(66, 72, 79));
        btnRemoverItemSelecionado.setText("Remover item selecionado");

        tblPecasAdicionadas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblPecasAdicionadas.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        tblPecasAdicionadas.setForeground(new java.awt.Color(66, 72, 79));
        tblPecasAdicionadas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Peça utilizada", "Quantidade", "Valor (R$)"
            }
        ));
        tblPecasAdicionadas.setRowHeight(30);
        jScrollPane1.setViewportView(tblPecasAdicionadas);

        btnPecas.setBackground(new java.awt.Color(5, 28, 73));
        btnPecas.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnPecas.setForeground(new java.awt.Color(255, 255, 255));
        btnPecas.setText("Peças");
        btnPecas.addActionListener(this::btnPecasActionPerformed);

        btnServicos.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnServicos.setForeground(new java.awt.Color(5, 28, 73));
        btnServicos.setText("Serviços");
        btnServicos.addActionListener(this::btnServicosActionPerformed);

        btnAdicionarOS.setBackground(new java.awt.Color(5, 28, 73));
        btnAdicionarOS.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnAdicionarOS.setForeground(new java.awt.Color(255, 255, 255));
        btnAdicionarOS.setText("Adicionar à OS");
        btnAdicionarOS.addActionListener(this::btnAdicionarOSActionPerformed);

        lblQuantidade.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblQuantidade.setForeground(new java.awt.Color(66, 72, 79));
        lblQuantidade.setText("Quantidade");

        txtQuantidade.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        txtQuantidade.setForeground(new java.awt.Color(5, 28, 73));

        btnVoltarOrdem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnVoltarOrdem.setForeground(new java.awt.Color(66, 72, 79));
        btnVoltarOrdem.setText("Voltar à ordem");

        cmbPecaDoCatalogo.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        cmbPecaDoCatalogo.setForeground(new java.awt.Color(66, 72, 79));
        cmbPecaDoCatalogo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione uma peça" }));

        txtResultadoAdicao.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtResultadoAdicao, javax.swing.GroupLayout.PREFERRED_SIZE, 1152, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1152, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                        .addComponent(btnServicos)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                                        .addComponent(btnPecas, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lblPecaDoCatalogo, javax.swing.GroupLayout.Alignment.LEADING))
                                .addComponent(cmbPecaDoCatalogo, javax.swing.GroupLayout.PREFERRED_SIZE, 653, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(39, 39, 39)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(txtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(28, 28, 28)
                                    .addComponent(btnAdicionarOS))
                                .addComponent(lblQuantidade))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnRemoverItemSelecionado)
                        .addGap(794, 794, 794)
                        .addComponent(btnVoltarOrdem)))
                .addGap(0, 72, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPecas, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnServicos, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPecaDoCatalogo)
                    .addComponent(lblQuantidade))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtQuantidade, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnAdicionarOS, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 2, Short.MAX_VALUE))
                    .addComponent(cmbPecaDoCatalogo))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(txtResultadoAdicao, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRemoverItemSelecionado, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltarOrdem, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(124, 124, 124))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblOrdensDeServico_OS.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblOrdensDeServico_OS.setForeground(new java.awt.Color(66, 72, 79));
        lblOrdensDeServico_OS.setText("Ordens de serviço  /  OS");

        lblNumeroOS.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNumeroOS.setForeground(new java.awt.Color(66, 72, 79));
        lblNumeroOS.setText("AQUI SERÁ O NUMERO DA OS");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(lblOrdensDeServico_OS)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNumeroOS)
                .addContainerGap(908, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOrdensDeServico_OS)
                    .addComponent(lblNumeroOS))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lblServicosPecasDaOS.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblServicosPecasDaOS.setForeground(new java.awt.Color(5, 28, 73));
        lblServicosPecasDaOS.setText("Serviços e peças da OS");

        lblNumeroOS2.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblNumeroOS2.setForeground(new java.awt.Color(66, 72, 79));
        lblNumeroOS2.setText("AQUI SERÁ O NUMERO DA OS");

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
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lblServicosPecasDaOS)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNumeroOS2))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblServicosPecasDaOS)
                    .addComponent(lblNumeroOS2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(490, Short.MAX_VALUE))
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

    private void btnAdicionarOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarOSActionPerformed
        if (osAtual == null) {
            JOptionPane.showMessageDialog(this, "Nenhuma OS selecionada.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int indice = cmbPecaDoCatalogo.getSelectedIndex();
        if (indice <= 0 || (indice - 1) >= catalogoPecas.size()) {
            JOptionPane.showMessageDialog(this, "Selecione uma peça do catálogo.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Pecas pecaSelecionada = catalogoPecas.get(indice - 1);
        String qtdTexto = txtQuantidade.getText().trim();

        try {
            osController.adicionarPeca(osAtual, pecaSelecionada, qtdTexto);
            cmbPecaDoCatalogo.setSelectedIndex(0);
            txtQuantidade.setText("");
            atualizarTela();
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro ao adicionar peça", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAdicionarOSActionPerformed

    private void btnPecasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPecasActionPerformed
        atualizarTela();
    }//GEN-LAST:event_btnPecasActionPerformed

    private void btnServicosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServicosActionPerformed
        navegarPara(new servicoRealizado(osAtual));
    }//GEN-LAST:event_btnServicosActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarOS;
    private javax.swing.JButton btnPecas;
    private javax.swing.JButton btnRemoverItemSelecionado;
    private javax.swing.JButton btnServicos;
    private javax.swing.JButton btnVoltarOrdem;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cmbPecaDoCatalogo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNumeroOS;
    private javax.swing.JLabel lblNumeroOS2;
    private javax.swing.JLabel lblOrdensDeServico_OS;
    private javax.swing.JLabel lblPecaDoCatalogo;
    private javax.swing.JLabel lblQuantidade;
    private javax.swing.JLabel lblServicosPecasDaOS;
    private javax.swing.JTable tblPecasAdicionadas;
    private javax.swing.JTextField txtQuantidade;
    private javax.swing.JTextField txtResultadoAdicao;
    // End of variables declaration//GEN-END:variables
}
