package View;

import Controller.LoginController;
import Model.Funcionario;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.Window;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class verificadorCPF extends javax.swing.JPanel {

    private final LoginController loginController = new LoginController();

    public verificadorCPF() {
        initComponents();
        configurarTela();
    }

    private void configurarTela() {
        Dimension tamanhoPopup = new Dimension(600, 320);
        setMinimumSize(tamanhoPopup);
        setPreferredSize(tamanhoPopup);

        // Como o campo foi criado como JPasswordField, deixa os dígitos do CPF visíveis
        txtCPFUsuario.setEchoChar((char) 0);

        btnConfirmar.addActionListener(evt -> verificarCpf());
        txtCPFUsuario.addActionListener(evt -> verificarCpf());
    }

    private void verificarCpf() {
        try {
            String cpf = new String(txtCPFUsuario.getPassword()).trim();
            Funcionario funcionario = loginController.buscarPorCpf(cpf);

            Window janelaAtual = SwingUtilities.getWindowAncestor(this);
            Window janelaPai = null;
            if (janelaAtual != null) {
                janelaPai = janelaAtual.getOwner();
                janelaAtual.dispose();
            }

            recuperarSenha painelRecuperar = new recuperarSenha(funcionario);
            JDialog popup = new JDialog(janelaPai, "Recuperar Senha", Dialog.ModalityType.APPLICATION_MODAL);
            popup.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            popup.getContentPane().add(painelRecuperar);
            popup.pack();
            popup.setLocationRelativeTo(janelaPai);
            popup.setResizable(false);
            popup.setVisible(true);
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            txtCPFUsuario.requestFocus();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblCPFUsuario = new javax.swing.JLabel();
        btnConfirmar = new javax.swing.JButton();
        txtCPFUsuario = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();

        setMinimumSize(new java.awt.Dimension(1550, 964));
        setPreferredSize(new java.awt.Dimension(1550, 964));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(5, 28, 73));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Recuperar Senha");

        lblCPFUsuario.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        lblCPFUsuario.setForeground(new java.awt.Color(255, 255, 255));
        lblCPFUsuario.setText("CPF do Usuário:");

        btnConfirmar.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnConfirmar.setForeground(new java.awt.Color(5, 28, 73));
        btnConfirmar.setText("Confirmar");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(lblCPFUsuario)
                .addGap(10, 10, 10)
                .addComponent(txtCPFUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(67, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(182, 182, 182))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(btnConfirmar)
                        .addGap(219, 219, 219))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel2)
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCPFUsuario)
                    .addComponent(txtCPFUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50)
                .addComponent(btnConfirmar)
                .addContainerGap())
        );

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 560, 280));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/planoFundo2.jpeg"))); // NOI18N
        jLabel1.setMaximumSize(new java.awt.Dimension(590, 460));
        jLabel1.setMinimumSize(new java.awt.Dimension(590, 460));
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 610, 320));
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblCPFUsuario;
    private javax.swing.JPasswordField txtCPFUsuario;
    // End of variables declaration//GEN-END:variables

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame frame = new javax.swing.JFrame("Teste Alterar Senha");
            frame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
            frame.add(new verificadorCPF());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
