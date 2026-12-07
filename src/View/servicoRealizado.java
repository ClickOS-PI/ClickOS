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
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.DefaultComboBoxModel;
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

        private List<Servicos> listaServicos = new ArrayList<>();
        private List<Tecnico> listaTecnicos = new ArrayList<>();

        public servicoRealizado() {
            initComponents();
            buttonGroup1.clearSelection();
            txtResultadoAdicao.setEditable(false);

            btnVoltarOrdem.addActionListener(evt -> voltarParaOS());
            btnRemoverItemSelecionado.addActionListener(evt -> removerServicoSelecionado());
            carregarCombos();
        }

        public servicoRealizado(OrdemServico os) {
            this.osAtual = os;

            initComponents();
            buttonGroup1.clearSelection();
            txtResultadoAdicao.setEditable(false);

            btnVoltarOrdem.addActionListener(evt -> voltarParaOS());
            btnRemoverItemSelecionado.addActionListener(evt -> removerServicoSelecionado());
            carregarCombos();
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
            cmbSelecioneUmServico.setEnabled(editavel);
            cmbSelecioneUmTecnico.setEnabled(editavel);
            btnAdicionarOS.setEnabled(editavel);
            btnRemoverItemSelecionado.setEnabled(editavel);
        }

        private void carregarCombos() {
            try {
                listaServicos = servicosController.listar();

                DefaultComboBoxModel<String> modelServicos = new DefaultComboBoxModel<>();
                modelServicos.addElement("Selecione um serviço...");

                for (Servicos servico : listaServicos) {
                    modelServicos.addElement(servico.getDescricaoDoServico());
                }

                cmbSelecioneUmServico.setModel(modelServicos);
            } catch (Exception erro) {
                JOptionPane.showMessageDialog(this, "Erro ao carregar serviços: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }

            try {
                listaTecnicos = tecnicoController.listar();

                DefaultComboBoxModel<String> modelTecnicos = new DefaultComboBoxModel<>();
                modelTecnicos.addElement("Selecione um técnico...");

                for (Tecnico tecnico : listaTecnicos) {
                    modelTecnicos.addElement(tecnico.getNomeCompleto());
                }

                cmbSelecioneUmTecnico.setModel(modelTecnicos);
            } catch (Exception erro) {
                JOptionPane.showMessageDialog(this, "Erro ao carregar técnicos: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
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

        private void removerServicoSelecionado() {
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
        lblQuemRealizouEsteServico = new javax.swing.JLabel();
        txtResultadoAdicao = new javax.swing.JTextField();
        btnVoltarOrdem = new javax.swing.JButton();
        cmbSelecioneUmServico = new javax.swing.JComboBox<>();
        cmbSelecioneUmTecnico = new javax.swing.JComboBox<>();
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

        lblQuemRealizouEsteServico.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        lblQuemRealizouEsteServico.setForeground(new java.awt.Color(66, 72, 79));
        lblQuemRealizouEsteServico.setText("Quem realizou este serviço?");

        txtResultadoAdicao.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N

        btnVoltarOrdem.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnVoltarOrdem.setForeground(new java.awt.Color(66, 72, 79));
        btnVoltarOrdem.setText("Voltar à ordem");

        cmbSelecioneUmServico.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione um serviço" }));

        cmbSelecioneUmTecnico.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione um técnico" }));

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
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(lblQualServicoFoiRealizado)
                                    .addGap(490, 490, 490))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(cmbSelecioneUmServico, javax.swing.GroupLayout.PREFERRED_SIZE, 680, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblQuemRealizouEsteServico)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(cmbSelecioneUmTecnico, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(28, 28, 28)
                                    .addComponent(btnAdicionarOS)))))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                            .addComponent(btnRemoverItemSelecionado)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnVoltarOrdem))
                        .addComponent(txtResultadoAdicao, javax.swing.GroupLayout.PREFERRED_SIZE, 1152, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAdicionarOS, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbSelecioneUmTecnico, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(cmbSelecioneUmServico, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(txtResultadoAdicao, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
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
                .addContainerGap(453, Short.MAX_VALUE))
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

        int indiceServico = cmbSelecioneUmServico.getSelectedIndex();
        int indiceTecnico = cmbSelecioneUmTecnico.getSelectedIndex();

        if (indiceServico <= 0 || indiceTecnico <= 0) {
            JOptionPane.showMessageDialog(this, "Selecione o serviço realizado e o técnico responsável.", "Campos obrigatórios", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Servicos servicoEscolhido = listaServicos.get(indiceServico - 1);
            Tecnico tecnicoEscolhido = listaTecnicos.get(indiceTecnico - 1);

            osController.adicionarServico(osAtual, servicoEscolhido, tecnicoEscolhido);
            cmbSelecioneUmServico.setSelectedIndex(0);
            cmbSelecioneUmTecnico.setSelectedIndex(0);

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
    private javax.swing.JComboBox<String> cmbSelecioneUmServico;
    private javax.swing.JComboBox<String> cmbSelecioneUmTecnico;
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
    private javax.swing.JTextField txtResultadoAdicao;
    // End of variables declaration//GEN-END:variables
}
