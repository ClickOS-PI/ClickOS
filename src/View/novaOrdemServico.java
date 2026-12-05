package View;

import Controller.ClienteController;
import Controller.EquipamentoController;
import Controller.OrdemServicoController;
import Model.Cliente;
import Model.Equipamento;
import Model.OrdemServico;
import Persistence.ClienteDAO;
import Persistence.EquipamentoDAO;
import Persistence.OrdemServicoDAO;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dialog;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class novaOrdemServico extends javax.swing.JPanel {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final EquipamentoDAO equipamentoDAO = new EquipamentoDAO();
    private final ClienteController clienteController = new ClienteController(clienteDAO);
    private final EquipamentoController equipamentoController = new EquipamentoController(equipamentoDAO);
    private final OrdemServicoController osController = new OrdemServicoController(
            new OrdemServicoDAO(clienteDAO, equipamentoDAO),
            clienteDAO
    );

    private List<Cliente> listaClientes = new ArrayList<>();
    private List<Equipamento> listaEquipamentos = new ArrayList<>();

    public novaOrdemServico() {
        initComponents();
        inicializarCampos();
        carregarCombos();
    }

    private void inicializarCampos() {
        dcAbertura.setDate(new Date());
        dcAbertura.setEnabled(false);

        txtStatusInicial.setText(OrdemServico.ORCAMENTO);
        txtStatusInicial.setEditable(false);

        lblTermoDeRisco.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblTermoDeRisco.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                abrirPopup(new termoDeRisco(), "Termo de Risco");
            }
        });
    }

    private void carregarCombos() {
        try {
            listaClientes = clienteController.listar();

            DefaultComboBoxModel<String> modelClientes = new DefaultComboBoxModel<>();
            modelClientes.addElement("Selecione um cliente...");

            for (Cliente cliente : listaClientes) {
                modelClientes.addElement(cliente.getNomeExibicao());
            }
            cmbCliente.setModel(modelClientes);

            listaEquipamentos = equipamentoController.listar();

            DefaultComboBoxModel<String> modelEquip = new DefaultComboBoxModel<>();
            modelEquip.addElement("Selecione equipamento...");

            for (Equipamento equipamento : listaEquipamentos) {
                modelEquip.addElement(equipamento.toString());
            }
            cmbEquipamento.setModel(modelEquip);
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar listas: " + erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirPopup(JPanel painel, String titulo) {
        Window janelaPai = SwingUtilities.getWindowAncestor(this);
        JDialog dialog = new JDialog(janelaPai, titulo, Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.getContentPane().add(painel);
        dialog.pack();
        dialog.setLocationRelativeTo(janelaPai);
        dialog.setVisible(true);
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

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblClienteEquipamento = new javax.swing.JLabel();
        cmbEquipamento = new javax.swing.JComboBox<>();
        bntCadastrarCliente = new javax.swing.JButton();
        lblCliente = new javax.swing.JLabel();
        lblEquipamento = new javax.swing.JLabel();
        cmbCliente = new javax.swing.JComboBox<>();
        bntNovoEquipamento = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        lblInformacoesOS = new javax.swing.JLabel();
        lblAbertura = new javax.swing.JLabel();
        lblPrevisaoConclusao = new javax.swing.JLabel();
        lblStatusInicial = new javax.swing.JLabel();
        txtStatusInicial = new javax.swing.JTextField();
        dcAbertura = new com.toedter.calendar.JDateChooser();
        dcPrevisaoConclusao = new com.toedter.calendar.JDateChooser();
        jPanel5 = new javax.swing.JPanel();
        lblProblemaRelatado = new javax.swing.JLabel();
        lblRelatoCliente = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtRelatoCliente = new javax.swing.JTextArea();
        jPanel6 = new javax.swing.JPanel();
        lblAvariasNaEntrada = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtAvariasNaEntrada = new javax.swing.JTextArea();
        bntEditarAvarias = new javax.swing.JButton();
        txtItensRecebidos = new javax.swing.JPanel();
        lblItensRecebidos = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextArea3 = new javax.swing.JTextArea();
        bntEditaritens = new javax.swing.JButton();
        rdbTermoDeRisco = new javax.swing.JRadioButton();
        lblTermoDeRisco = new javax.swing.JLabel();
        bntSalvarOS = new javax.swing.JButton();
        bntCancelar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        lblNovaOrdemDeServico = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        lblOrdensDeServico_NovaOS = new javax.swing.JLabel();

        setToolTipText("Ordem de Serviço");

        jPanel1.setToolTipText("Painel de Atendimento");
        jPanel1.setPreferredSize(new java.awt.Dimension(1361, 1361));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(241, 244, 248));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblClienteEquipamento.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblClienteEquipamento.setForeground(new java.awt.Color(66, 72, 79));
        lblClienteEquipamento.setText("Cliente e Equipamento");

        cmbEquipamento.setBackground(new java.awt.Color(255, 255, 255));
        cmbEquipamento.setForeground(new java.awt.Color(66, 72, 79));
        cmbEquipamento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione equipamento..." }));

        bntCadastrarCliente.setBackground(new java.awt.Color(255, 255, 255));
        bntCadastrarCliente.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntCadastrarCliente.setForeground(new java.awt.Color(66, 72, 79));
        bntCadastrarCliente.setText("Cadastrar cliente");
        bntCadastrarCliente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bntCadastrarCliente.addActionListener(this::bntCadastrarClienteActionPerformed);

        lblCliente.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblCliente.setForeground(new java.awt.Color(66, 72, 79));
        lblCliente.setText("Cliente*");

        lblEquipamento.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblEquipamento.setForeground(new java.awt.Color(66, 72, 79));
        lblEquipamento.setText("Equipamento*");

        cmbCliente.setBackground(new java.awt.Color(255, 255, 255));
        cmbCliente.setForeground(new java.awt.Color(66, 72, 79));
        cmbCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecione um cliente..." }));

        bntNovoEquipamento.setBackground(new java.awt.Color(255, 255, 255));
        bntNovoEquipamento.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntNovoEquipamento.setForeground(new java.awt.Color(66, 72, 79));
        bntNovoEquipamento.setText("Novo equipamento");
        bntNovoEquipamento.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bntNovoEquipamento.addActionListener(this::bntNovoEquipamentoActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(lblEquipamento)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cmbCliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cmbEquipamento, 0, 618, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(bntCadastrarCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(bntNovoEquipamento, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblClienteEquipamento)
                                    .addComponent(lblCliente))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(lblClienteEquipamento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblCliente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bntCadastrarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblEquipamento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbEquipamento, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bntNovoEquipamento, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(84, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblInformacoesOS.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblInformacoesOS.setForeground(new java.awt.Color(66, 72, 79));
        lblInformacoesOS.setText("Informações da OS");

        lblAbertura.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblAbertura.setForeground(new java.awt.Color(66, 72, 79));
        lblAbertura.setText("Abertura");

        lblPrevisaoConclusao.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblPrevisaoConclusao.setForeground(new java.awt.Color(66, 72, 79));
        lblPrevisaoConclusao.setText("Previsão de conclusão (opcional)");

        lblStatusInicial.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblStatusInicial.setForeground(new java.awt.Color(66, 72, 79));
        lblStatusInicial.setText("Status inicial");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblInformacoesOS)
                            .addComponent(lblPrevisaoConclusao))
                        .addContainerGap(185, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(dcPrevisaoConclusao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(dcAbertura, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblAbertura))
                                .addGap(20, 20, 20)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(lblStatusInicial)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(txtStatusInicial))))
                        .addGap(8, 8, 8))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(lblInformacoesOS)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAbertura)
                    .addComponent(lblStatusInicial))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtStatusInicial, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(dcAbertura, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPrevisaoConclusao)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(dcPrevisaoConclusao, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblProblemaRelatado.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblProblemaRelatado.setForeground(new java.awt.Color(66, 72, 79));
        lblProblemaRelatado.setText("Problema relatado");

        lblRelatoCliente.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblRelatoCliente.setForeground(new java.awt.Color(66, 72, 79));
        lblRelatoCliente.setText("Relato do cliente *");

        txtRelatoCliente.setBackground(new java.awt.Color(255, 255, 255));
        txtRelatoCliente.setColumns(20);
        txtRelatoCliente.setRows(5);
        txtRelatoCliente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane1.setViewportView(txtRelatoCliente);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1300, Short.MAX_VALUE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblProblemaRelatado)
                            .addComponent(lblRelatoCliente))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblProblemaRelatado, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblRelatoCliente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblAvariasNaEntrada.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblAvariasNaEntrada.setForeground(new java.awt.Color(66, 72, 79));
        lblAvariasNaEntrada.setText("Avarias na entrada");

        jLabel13.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(66, 72, 79));
        jLabel13.setText("Registre aqui as condições físicas na entrada *");

        txtAvariasNaEntrada.setBackground(new java.awt.Color(255, 255, 255));
        txtAvariasNaEntrada.setColumns(20);
        txtAvariasNaEntrada.setRows(5);
        txtAvariasNaEntrada.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane2.setViewportView(txtAvariasNaEntrada);

        bntEditarAvarias.setBackground(new java.awt.Color(255, 255, 255));
        bntEditarAvarias.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntEditarAvarias.setForeground(new java.awt.Color(66, 72, 79));
        bntEditarAvarias.setText("Editar avarias");
        bntEditarAvarias.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bntEditarAvarias.addActionListener(this::bntEditarAvariasActionPerformed);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblAvariasNaEntrada)
                            .addComponent(jLabel13))
                        .addGap(0, 364, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(bntEditarAvarias, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblAvariasNaEntrada)
                .addGap(18, 18, 18)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(bntEditarAvarias, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        txtItensRecebidos.setBackground(new java.awt.Color(255, 255, 255));
        txtItensRecebidos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblItensRecebidos.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblItensRecebidos.setForeground(new java.awt.Color(66, 72, 79));
        lblItensRecebidos.setText("Itens recebidos");

        jLabel15.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(66, 72, 79));
        jLabel15.setText("Registre o que foi entregue com o aparelho *");

        jTextArea3.setBackground(new java.awt.Color(255, 255, 255));
        jTextArea3.setColumns(20);
        jTextArea3.setRows(5);
        jTextArea3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane3.setViewportView(jTextArea3);

        bntEditaritens.setBackground(new java.awt.Color(255, 255, 255));
        bntEditaritens.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntEditaritens.setForeground(new java.awt.Color(66, 72, 79));
        bntEditaritens.setText("Editar itens");
        bntEditaritens.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bntEditaritens.addActionListener(this::bntEditaritensActionPerformed);

        javax.swing.GroupLayout txtItensRecebidosLayout = new javax.swing.GroupLayout(txtItensRecebidos);
        txtItensRecebidos.setLayout(txtItensRecebidosLayout);
        txtItensRecebidosLayout.setHorizontalGroup(
            txtItensRecebidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(txtItensRecebidosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(txtItensRecebidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3)
                    .addGroup(txtItensRecebidosLayout.createSequentialGroup()
                        .addGroup(txtItensRecebidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblItensRecebidos)
                            .addComponent(jLabel15))
                        .addGap(0, 350, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, txtItensRecebidosLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(bntEditaritens, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        txtItensRecebidosLayout.setVerticalGroup(
            txtItensRecebidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(txtItensRecebidosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblItensRecebidos)
                .addGap(18, 18, 18)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(bntEditaritens, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        rdbTermoDeRisco.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        rdbTermoDeRisco.setText("O cliente aceitou o termo de risco *");

        lblTermoDeRisco.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        lblTermoDeRisco.setForeground(new java.awt.Color(0, 102, 255));
        lblTermoDeRisco.setText("Ler termo de risco");

        bntSalvarOS.setBackground(new java.awt.Color(5, 28, 73));
        bntSalvarOS.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntSalvarOS.setForeground(new java.awt.Color(255, 255, 255));
        bntSalvarOS.setText("Salvar OS");
        bntSalvarOS.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bntSalvarOS.addActionListener(this::bntSalvarOSActionPerformed);

        bntCancelar.setBackground(new java.awt.Color(255, 255, 255));
        bntCancelar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bntCancelar.setForeground(new java.awt.Color(66, 72, 79));
        bntCancelar.setText("Cancelar");
        bntCancelar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bntCancelar.addActionListener(this::bntCancelarActionPerformed);

        jLabel2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(123, 136, 152));
        jLabel2.setText("Preencha os campos com asterisco para salvar a ordem de serviço.");

        lblNovaOrdemDeServico.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblNovaOrdemDeServico.setForeground(new java.awt.Color(5, 28, 73));
        lblNovaOrdemDeServico.setText("Nova ordem de serviço");

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblOrdensDeServico_NovaOS.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblOrdensDeServico_NovaOS.setForeground(new java.awt.Color(66, 72, 79));
        lblOrdensDeServico_NovaOS.setText("Ordens de serviço / Nova OS");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(lblOrdensDeServico_NovaOS)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblOrdensDeServico_NovaOS)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(lblNovaOrdemDeServico, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(rdbTermoDeRisco)
                                    .addComponent(lblTermoDeRisco))
                                .addGap(421, 421, 421))
                            .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtItensRecebidos, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(bntCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(bntSalvarOS, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(35, 35, 35))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblNovaOrdemDeServico)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(37, 37, 37)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtItensRecebidos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(44, 44, 44)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(rdbTermoDeRisco)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblTermoDeRisco))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(bntSalvarOS, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(bntCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(431, Short.MAX_VALUE))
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

    private void bntSalvarOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntSalvarOSActionPerformed
        if (!rdbTermoDeRisco.isSelected()) {
            JOptionPane.showMessageDialog(
                    this,
                    "É obrigatório marcar que o cliente aceitou o termo de risco.",
                    "Termo de risco obrigatório",
                    JOptionPane.WARNING_MESSAGE
            );
            rdbTermoDeRisco.requestFocus();
            return;
        }

        int idxCliente = cmbCliente.getSelectedIndex();
        Cliente clienteSelecionado = null;
        if (idxCliente > 0) {
            clienteSelecionado = listaClientes.get(idxCliente - 1);
        }

        int idxEquip = cmbEquipamento.getSelectedIndex();
        Equipamento equipSelecionado = null;
        if (idxEquip > 0) {
            equipSelecionado = listaEquipamentos.get(idxEquip - 1);
        }

        String previsaoTexto = "";
        if (dcPrevisaoConclusao.getDate() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            previsaoTexto = sdf.format(dcPrevisaoConclusao.getDate());
        }

        try {
            OrdemServico osCriada = osController.abrir(
                    clienteSelecionado,
                    equipSelecionado,
                    txtRelatoCliente.getText().trim(),
                    txtAvariasNaEntrada.getText().trim(),
                    jTextArea3.getText().trim(),
                    previsaoTexto
            );

            osController.aprovarOrcamento(osCriada, rdbTermoDeRisco.isSelected());

            JOptionPane.showMessageDialog(this, "Ordem de Serviço " + osCriada.getNumeroFormatado() + " salva com sucesso!");
            navegarPara(new OS(osCriada));
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro ao salvar OS", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_bntSalvarOSActionPerformed

    private void bntCadastrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntCadastrarClienteActionPerformed
        abrirPopup(new cadastrarCliente(), "Cadastrar Cliente");

        carregarCombos();
    }//GEN-LAST:event_bntCadastrarClienteActionPerformed

    private void bntNovoEquipamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntNovoEquipamentoActionPerformed
        abrirPopup(new cadastrarEquipamento(), "Cadastrar Equipamento");

        carregarCombos();
    }//GEN-LAST:event_bntNovoEquipamentoActionPerformed

    private void bntCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntCancelarActionPerformed
        boolean confirmou = descartarOrdemServico.confirmarDescarte(this);

        if (confirmou) {
            navegarPara(new ordemServico());
        }
    }//GEN-LAST:event_bntCancelarActionPerformed

    private void bntEditarAvariasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntEditarAvariasActionPerformed
        avariasEntrada painel = new avariasEntrada(textoAvarias -> {
            txtAvariasNaEntrada.setText(textoAvarias);
        });

        abrirPopup(painel, "Avarias na Entrada");
    }//GEN-LAST:event_bntEditarAvariasActionPerformed

    private void bntEditaritensActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntEditaritensActionPerformed
        itensRecebidos painel = new itensRecebidos(textoItens -> {
            jTextArea3.setText(textoItens);
        });
        
        abrirPopup(painel, "Itens Recebidos");
    }//GEN-LAST:event_bntEditaritensActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bntCadastrarCliente;
    private javax.swing.JButton bntCancelar;
    private javax.swing.JButton bntEditarAvarias;
    private javax.swing.JButton bntEditaritens;
    private javax.swing.JButton bntNovoEquipamento;
    private javax.swing.JButton bntSalvarOS;
    private javax.swing.JComboBox<String> cmbCliente;
    private javax.swing.JComboBox<String> cmbEquipamento;
    private com.toedter.calendar.JDateChooser dcAbertura;
    private com.toedter.calendar.JDateChooser dcPrevisaoConclusao;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea jTextArea3;
    private javax.swing.JLabel lblAbertura;
    private javax.swing.JLabel lblAvariasNaEntrada;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblClienteEquipamento;
    private javax.swing.JLabel lblEquipamento;
    private javax.swing.JLabel lblInformacoesOS;
    private javax.swing.JLabel lblItensRecebidos;
    private javax.swing.JLabel lblNovaOrdemDeServico;
    private javax.swing.JLabel lblOrdensDeServico_NovaOS;
    private javax.swing.JLabel lblPrevisaoConclusao;
    private javax.swing.JLabel lblProblemaRelatado;
    private javax.swing.JLabel lblRelatoCliente;
    private javax.swing.JLabel lblStatusInicial;
    private javax.swing.JLabel lblTermoDeRisco;
    private javax.swing.JRadioButton rdbTermoDeRisco;
    private javax.swing.JTextArea txtAvariasNaEntrada;
    private javax.swing.JPanel txtItensRecebidos;
    private javax.swing.JTextArea txtRelatoCliente;
    private javax.swing.JTextField txtStatusInicial;
    // End of variables declaration//GEN-END:variables
}
