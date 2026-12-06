package View;

import Controller.LoginController;
import Model.Funcionario;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.prefs.Preferences;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class telaLogin extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(telaLogin.class.getName());
    private final LoginController loginController = new LoginController();
    private final Preferences prefs = Preferences.userNodeForPackage(telaLogin.class);

    private boolean senhaVisivel = false;
    private char echoPadrao;

    public telaLogin() {
        initComponents();
        setLocationRelativeTo(null);

        echoPadrao = txtSenha.getEchoChar();

        btnMostrarSenha.addActionListener(evt -> {
            if (senhaVisivel) {
                txtSenha.setEchoChar(echoPadrao);
                btnMostrarSenha.setText("Mostrar");
                senhaVisivel = false;
            } else {
                txtSenha.setEchoChar((char) 0);
                btnMostrarSenha.setText("Ocultar");
                senhaVisivel = true;
            }
        });

        String usuarioSalvo = prefs.get("usuarioSalvo", "");

        if (!usuarioSalvo.isEmpty()) {
            txtUsuario.setText(usuarioSalvo);
            chkLembrarMe.setSelected(true);
        }

        lblEsqueciSenha.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblEsqueciSenha.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                abrirPopupVerificadorCPF();
            }
        });

        java.awt.Container conteudoOriginal = getContentPane();

        conteudoOriginal.setPreferredSize(
                new java.awt.Dimension(1550, 964));

        javax.swing.JPanel fundo = new javax.swing.JPanel(new java.awt.GridBagLayout());

        fundo.setBackground(
                new java.awt.Color(241, 244, 248));
        fundo.add(conteudoOriginal);

        setContentPane(fundo);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private boolean abrirPopupAlterarSenha(Funcionario funcionario) {
        alterarSenha painel = new alterarSenha(funcionario);
        JDialog popup = new JDialog(this, "Alterar Senha", true);

        popup.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        popup.getContentPane().add(painel);
        popup.pack();
        popup.setLocationRelativeTo(this);
        popup.setResizable(false);
        popup.setVisible(true);

        return painel.isSenhaAlterada();
    }

    private void abrirPopupVerificadorCPF() {
        verificadorCPF painel = new verificadorCPF();
        JDialog popup = new JDialog(this, "Verificar CPF", true);

        popup.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        popup.getContentPane().add(painel);
        popup.pack();
        popup.setLocationRelativeTo(this);
        popup.setResizable(false);
        popup.setVisible(true);
    }

    private void abrirSistemaPrincipal() {
        JFrame framePrincipal = new JFrame("ClickOS - Gestão de Ordens de Serviço");

        framePrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        framePrincipal.getContentPane().add(new menuInterativo());
        framePrincipal.setMinimumSize(new java.awt.Dimension(1024, 650));
        framePrincipal.setExtendedState(JFrame.MAXIMIZED_BOTH);
        framePrincipal.setLocationRelativeTo(null);
        framePrincipal.setVisible(true);

        this.dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnMostrarSenha = new javax.swing.JButton();
        txtSenha = new javax.swing.JPasswordField();
        jLabel5 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        chkLembrarMe = new javax.swing.JCheckBox();
        lblEsqueciSenha = new javax.swing.JLabel();
        btnEntrar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Tela de Login");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(5, 28, 73));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("ClickOs");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(182, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(177, 177, 177))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 180, 490, 80));

        jLabel3.setFont(new java.awt.Font("Arial", 2, 12)); // NOI18N
        jLabel3.setText("Digite seu usuário e senha para acessar o sistema");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 270, 280, -1));

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(5, 28, 73));
        jLabel4.setText("Senha:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 400, -1, -1));

        btnMostrarSenha.setText("Mostrar");
        getContentPane().add(btnMostrarSenha, new org.netbeans.lib.awtextra.AbsoluteConstraints(1350, 390, -1, 40));
        getContentPane().add(txtSenha, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 390, 380, 40));

        jLabel5.setBackground(new java.awt.Color(0, 0, 0));
        jLabel5.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(5, 28, 73));
        jLabel5.setText("Usuário:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 340, -1, -1));
        getContentPane().add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 330, 380, 40));

        chkLembrarMe.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        chkLembrarMe.setText("Lembrar-me");
        getContentPane().add(chkLembrarMe, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 460, 110, 30));

        lblEsqueciSenha.setBackground(new java.awt.Color(0, 0, 0));
        lblEsqueciSenha.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        lblEsqueciSenha.setForeground(new java.awt.Color(0, 102, 255));
        lblEsqueciSenha.setText("Esqueci minha senha?");
        getContentPane().add(lblEsqueciSenha, new org.netbeans.lib.awtextra.AbsoluteConstraints(1200, 460, 160, 30));

        btnEntrar.setBackground(new java.awt.Color(5, 28, 73));
        btnEntrar.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        btnEntrar.setForeground(new java.awt.Color(255, 255, 255));
        btnEntrar.setText("Entrar");
        btnEntrar.addActionListener(this::btnEntrarActionPerformed);
        getContentPane().add(btnEntrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 520, 460, 50));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/planoFundo1.jpeg"))); // NOI18N
        jLabel2.setText("jLabel2");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1550, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEntrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEntrarActionPerformed
        try {
            String login = txtUsuario.getText().trim();
            String senha = new String(txtSenha.getPassword());

            Funcionario funcionario = loginController.entrar(login, senha);

            if (chkLembrarMe.isSelected()) {
                prefs.put("usuarioSalvo", login);
            } else {
                prefs.remove("usuarioSalvo");
            }

            if (funcionario.getPrimeiroAcesso()) {
                JOptionPane.showMessageDialog(this, "Primeiro acesso detectado. Altere sua senha para continuar.");

                boolean alterou = abrirPopupAlterarSenha(funcionario);

                if (alterou) {
                    abrirSistemaPrincipal();
                }
            } else {
                abrirSistemaPrincipal();
            }
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro de Login", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEntrarActionPerformed

    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(() -> new telaLogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEntrar;
    private javax.swing.JButton btnMostrarSenha;
    private javax.swing.JCheckBox chkLembrarMe;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblEsqueciSenha;
    private javax.swing.JPasswordField txtSenha;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
