package View;

import Controller.OrdemServicoController;
import Controller.ServicosController;
import Controller.TecnicoController;
import Model.OrdemServico;
import Model.ServicoOS;
import Model.Servicos;
import Model.Tecnico;
import Persistence.ClienteDAO;
import Persistence.EquipamentoDAO;
import Persistence.OrdemServicoDAO;
import Persistence.ServicosDAO;
import Persistence.TecnicoDAO;
import java.awt.Container;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class servicoRealizado extends javax.swing.JPanel {

    private OrdemServico osAtual;
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
    private final OrdemServicoController osController = new OrdemServicoController(
            new OrdemServicoDAO(clienteDAO, equipamentoDAO),
            clienteDAO
    );
    private final ServicosController servicosController = new ServicosController(new ServicosDAO());
    private final TecnicoController tecnicoController = new TecnicoController(new TecnicoDAO());

    public servicoRealizado() {
        initComponents();
        buttonGroup1.clearSelection();
        txtResultadoAdicao.setEditable(false);

        btnVoltarOrdem.addActionListener(evt -> voltarParaOS());
    }

    public servicoRealizado(OrdemServico os) {
        this.osAtual = os;

        initComponents();
        buttonGroup1.clearSelection();
        txtResultadoAdicao.setEditable(false);

        btnVoltarOrdem.addActionListener(evt -> voltarParaOS());
        atualizarTela();
    }

    private void atualizarTela() {
        if (osAtual == null) {
            return;
        }

        lblNumeroOS.setText(osAtual.getNumeroFormatado());
        lblNumeroOS2.setText(osAtual.getNumeroFormatado());

        NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Serviço realizado", "Realizado por", "Valor (R$)"}, 0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (ServicoOS servico : osAtual.getServicos()) {
            String nomeServico;
            if (servico.getServico() != null) {
                nomeServico = servico.getServico().getDescricaoDoServico();
            } else {
                nomeServico = "--";
            }

            String nomeTecnico;
            if (servico.getTecnico() != null) {
                nomeTecnico = servico.getTecnico().getNomeCompleto();
            } else {
                nomeTecnico = "--";
            }

            model.addRow(new Object[]{
                nomeServico,
                nomeTecnico,
                moeda.format(servico.getValorServico())
            });
        }

        tblServicoAdicionado.setModel(model);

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

    private void navegarPara(JPanel novaTela) {
        Container pai = SwingUtilities.getAncestorOfClass(menuInterativo.class, this);
        if (pai instanceof menuInterativo) {
            ((menuInterativo) pai).mostrarTela(novaTela);
        }
    }

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {
        if (osAtual == null) {
            return;
        }

        int linha = tblServicoAdicionado.getSelectedRow();
        if (linha < 0 || linha >= osAtual.getServicos().size()) {
            JOptionPane.showMessageDialog(this, "Selecione um serviço na tabela para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            ServicoOS item = osAtual.getServicos().get(linha);

            osController.removerServico(osAtual, item);
            atualizarTela();
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro ao remover serviço", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblQualServicoFoiRealizado = new javax.swing.JLabel();
        btnRemoverItemSelecionado = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblServicoAdicionado = new javax.swing.JTable();
        btnServicos = new javax.swing.JButton();
        btnPecas = new javax.swing.JButton();
        btnAdicionarOS = new javax.swing.JButton();
        txtQualServicoFoiRealizado = new javax.swing.JTextField();
        lblQuemRealizouEsteServico = new javax.swing.JLabel();
        txtQuemRealizouEsteServico = new javax.swing.JTextField();
        txtResultadoAdicao = new javax.swing.JTextField();
        btnVoltarOrdem = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        lblOrdensDeServico_OS = new javax.swing.JLabel();
        lblNumeroOS = new javax.swing.JLabel();
        ServicosPecasDaOS = new javax.swing.JLabel();
        lblNumeroOS2 = new javax.swing.JLabel();

        setToolTipText("Serviços e Peças");

        jPanel1.setToolTipText("Cliente");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setForeground(new java.awt.Color(66, 72, 79));

        lblQualServicoFoiRealizado.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblQualServicoFoiRealizado.setForeground(new java.awt.Color(66, 72, 79));
        lblQualServicoFoiRealizado.setText("Qual serviço foi realizado?");

        btnRemoverItemSelecionado.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnRemoverItemSelecionado.setForeground(new java.awt.Color(66, 72, 79));
        btnRemoverItemSelecionado.setText("Remover item selecionado");

        tblServicoAdicionado.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        tblServicoAdicionado.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        tblServicoAdicionado.setForeground(new java.awt.Color(66, 72, 79));
        tblServicoAdicionado.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Serviço realizado", "Realizado por", "Valor (R$)"
            }
        ));
        tblServicoAdicionado.setRowHeight(30);
        jScrollPane1.setViewportView(tblServicoAdicionado);

        btnServicos.setBackground(new java.awt.Color(5, 28, 73));
        btnServicos.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnServicos.setForeground(new java.awt.Color(255, 255, 255));
        btnServicos.setText("Serviços");
        btnServicos.addActionListener(this::btnServicosActionPerformed);

        btnPecas.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnPecas.setForeground(new java.awt.Color(5, 28, 73));
        btnPecas.setText("Peças");
        btnPecas.addActionListener(this::btnPecasActionPerformed);

        btnAdicionarOS.setBackground(new java.awt.Color(5, 28, 73));
        btnAdicionarOS.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnAdicionarOS.setForeground(new java.awt.Color(255, 255, 255));
        btnAdicionarOS.setText("Adicionar à OS");
        btnAdicionarOS.addActionListener(this::btnAdicionarOSActionPerformed);

        txtQualServicoFoiRealizado.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        txtQualServicoFoiRealizado.setForeground(new java.awt.Color(5, 28, 73));

        lblQuemRealizouEsteServico.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblQuemRealizouEsteServico.setForeground(new java.awt.Color(66, 72, 79));
        lblQuemRealizouEsteServico.setText("Quem realizou este serviço?");

        txtQuemRealizouEsteServico.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        txtQuemRealizouEsteServico.setForeground(new java.awt.Color(5, 28, 73));

        txtResultadoAdicao.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        txtResultadoAdicao.setText("Ex: Serviços R$ 90,00 + Peças R$ 150,00 Total estimado R$ 240,00");

        btnVoltarOrdem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnVoltarOrdem.setForeground(new java.awt.Color(66, 72, 79));
        btnVoltarOrdem.setText("Voltar à ordem");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnServicos)
                        .addGap(10, 10, 10)
                        .addComponent(btnPecas, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1152, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtQualServicoFoiRealizado, javax.swing.GroupLayout.PREFERRED_SIZE, 680, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblQualServicoFoiRealizado))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(txtQuemRealizouEsteServico, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(28, 28, 28)
                                    .addComponent(btnAdicionarOS))
                                .addComponent(lblQuemRealizouEsteServico))))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                            .addComponent(btnRemoverItemSelecionado)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnVoltarOrdem))
                        .addComponent(txtResultadoAdicao, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 1152, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblQualServicoFoiRealizado)
                    .addComponent(lblQuemRealizouEsteServico))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnAdicionarOS, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 2, Short.MAX_VALUE))
                    .addComponent(txtQualServicoFoiRealizado, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtQuemRealizouEsteServico, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(76, 76, 76)
                .addComponent(txtResultadoAdicao, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(112, 112, 112)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRemoverItemSelecionado, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltarOrdem, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(209, 209, 209))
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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

        ServicosPecasDaOS.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        ServicosPecasDaOS.setForeground(new java.awt.Color(5, 28, 73));
        ServicosPecasDaOS.setText("Serviços e peças da OS");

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
                        .addComponent(ServicosPecasDaOS)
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
                    .addComponent(ServicosPecasDaOS)
                    .addComponent(lblNumeroOS2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(466, Short.MAX_VALUE))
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

        String textoServico = txtQualServicoFoiRealizado.getText().trim();
        String textoTecnico = txtQuemRealizouEsteServico.getText().trim();

        if (textoServico.isEmpty() || textoTecnico.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o serviço realizado e o técnico responsável.", "Campos obrigatórios", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            List<Servicos> servicosEncontrados = servicosController.buscar(textoServico);
            if (servicosEncontrados.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Serviço não encontrado no catálogo: " + textoServico, "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            List<Tecnico> tecnicosEncontrados = tecnicoController.buscar(textoTecnico);
            if (tecnicosEncontrados.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Técnico não encontrado no cadastro: " + textoTecnico, "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            osController.adicionarServico(osAtual, servicosEncontrados.get(0), tecnicosEncontrados.get(0));
            txtQualServicoFoiRealizado.setText("");
            txtQuemRealizouEsteServico.setText("");
            
            atualizarTela();
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro ao adicionar serviço", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAdicionarOSActionPerformed

    private void btnServicosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServicosActionPerformed
        atualizarTela();
    }//GEN-LAST:event_btnServicosActionPerformed

    private void btnPecasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPecasActionPerformed
        navegarPara(new servicoRealizado2(osAtual));
    }//GEN-LAST:event_btnPecasActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel ServicosPecasDaOS;
    private javax.swing.JButton btnAdicionarOS;
    private javax.swing.JButton btnPecas;
    private javax.swing.JButton btnRemoverItemSelecionado;
    private javax.swing.JButton btnServicos;
    private javax.swing.JButton btnVoltarOrdem;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNumeroOS;
    private javax.swing.JLabel lblNumeroOS2;
    private javax.swing.JLabel lblOrdensDeServico_OS;
    private javax.swing.JLabel lblQualServicoFoiRealizado;
    private javax.swing.JLabel lblQuemRealizouEsteServico;
    private javax.swing.JTable tblServicoAdicionado;
    private javax.swing.JTextField txtQualServicoFoiRealizado;
    private javax.swing.JTextField txtQuemRealizouEsteServico;
    private javax.swing.JTextField txtResultadoAdicao;
    // End of variables declaration//GEN-END:variables
}
