package View;

import Controller.LoginController;
import Model.Funcionario;
import java.awt.Dimension;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class alterarSenha extends javax.swing.JPanel {

    private Funcionario funcionario;
    private boolean senhaAlterada = false;
    private boolean modoRecuperacao = false;
    private boolean senhasVisiveis = false;
    private char echoPadrao;
    private final LoginController loginController = new LoginController();

    public alterarSenha() {
        initComponents();
        configurarTela();
    }

    public alterarSenha(Funcionario funcionario) {
        this.funcionario = funcionario;
        this.modoRecuperacao = false;

        initComponents();
        configurarTela();
    }

    public alterarSenha(Funcionario funcionario, boolean modoRecuperacao) {
        this.funcionario = funcionario;
        this.modoRecuperacao = modoRecuperacao;

        initComponents();
        configurarTela();
    }

    public boolean isSenhaAlterada() {
        return senhaAlterada;
    }

    private void configurarTela() {
        Dimension tamanhoPopup = new Dimension(590, 460);
        setMinimumSize(tamanhoPopup);
        setPreferredSize(tamanhoPopup);

        echoPadrao = txtNovaSenha.getEchoChar();

        if (modoRecuperacao) {
            jLabel2.setText("Recupere sua senha");
            jLabel3.setVisible(false);
            txtSenhaAtual.setVisible(false);
        }

        btnMostrarSenha.addActionListener(evt -> alternarVisibilidadeSenhas());
        btnSalvar.addActionListener(evt -> salvarNovaSenha());
        btnLimpar.addActionListener(evt -> limparCampos());
    }

    private void alternarVisibilidadeSenhas() {
        if (senhasVisiveis) {
            txtSenhaAtual.setEchoChar(echoPadrao);
            txtNovaSenha.setEchoChar(echoPadrao);
            txtConfirmarSenha.setEchoChar(echoPadrao);
            btnMostrarSenha.setText("Mostrar senhas");
            senhasVisiveis = false;
        } else {
            txtSenhaAtual.setEchoChar((char) 0);
            txtNovaSenha.setEchoChar((char) 0);
            txtConfirmarSenha.setEchoChar((char) 0);
            btnMostrarSenha.setText("Ocultar senhas");
            senhasVisiveis = true;
        }
    }

    private void salvarNovaSenha() {
        try {
            String novaSenha = new String(txtNovaSenha.getPassword());
            String confirmarSenha = new String(txtConfirmarSenha.getPassword());

            txtNovaSenha.setPreferredSize(new Dimension(283, 34));
            txtNovaSenha.setMinimumSize(new Dimension(283, 34));

            if (modoRecuperacao) {
                loginController.recuperarSenha(funcionario, novaSenha, confirmarSenha);
            } else {
                String senhaAtual = new String(txtSenhaAtual.getPassword());
                loginController.alterarSenha(funcionario, senhaAtual, novaSenha, confirmarSenha);
            }

            senhaAlterada = true;
            JOptionPane.showMessageDialog(this, "Senha alterada com sucesso!");

            java.awt.Window janela = SwingUtilities.getWindowAncestor(this);
            if (janela != null) {
                janela.dispose();
            }
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limparCampos() {
        txtSenhaAtual.setText("");
        txtNovaSenha.setText("");
        txtConfirmarSenha.setText("");

        if (modoRecuperacao) {
            txtNovaSenha.requestFocus();
        } else {
            txtSenhaAtual.requestFocus();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnSalvar = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        txtSenhaAtual = new javax.swing.JPasswordField();
        txtConfirmarSenha = new javax.swing.JPasswordField();
        txtNovaSenha = new javax.swing.JPasswordField();
        btnMostrarSenha = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setMinimumSize(new java.awt.Dimension(1550, 964));
        setPreferredSize(new java.awt.Dimension(1550, 964));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(5, 28, 73));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Altere sua senha");

        jLabel3.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Senha atual:");

        jLabel4.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Nova senha:");

        jLabel5.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Confirmar senha:");

        btnSalvar.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnSalvar.setForeground(new java.awt.Color(5, 28, 73));
        btnSalvar.setText("Salvar");

        btnLimpar.setBackground(new java.awt.Color(150, 12, 18));
        btnLimpar.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnLimpar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpar.setText("Limpar");

        txtNovaSenha.addActionListener(this::txtNovaSenhaActionPerformed);

        btnMostrarSenha.setText(" Mostrar Senha");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtConfirmarSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3))
                        .addGap(42, 42, 42)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtSenhaAtual, javax.swing.GroupLayout.DEFAULT_SIZE, 283, Short.MAX_VALUE)
                            .addComponent(txtNovaSenha))))
                .addGap(10, 10, 10)
                .addComponent(btnMostrarSenha)
                .addGap(0, 5, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(174, 174, 174))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(97, 97, 97))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel2)
                .addGap(60, 60, 60)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtSenhaAtual, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtNovaSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtConfirmarSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMostrarSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(49, 49, 49)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLimpar)
                    .addComponent(btnSalvar))
                .addContainerGap(70, Short.MAX_VALUE))
        );

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 560, 420));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/planoFundo2.jpeg"))); // NOI18N
        jLabel1.setMaximumSize(new java.awt.Dimension(590, 460));
        jLabel1.setMinimumSize(new java.awt.Dimension(590, 460));
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 590, 460));
    }// </editor-fold>//GEN-END:initComponents

    private void txtNovaSenhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNovaSenhaActionPerformed
        txtNovaSenha.requestFocus();
    }//GEN-LAST:event_txtNovaSenhaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnMostrarSenha;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField txtConfirmarSenha;
    private javax.swing.JPasswordField txtNovaSenha;
    private javax.swing.JPasswordField txtSenhaAtual;
    // End of variables declaration//GEN-END:variables

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame frame = new javax.swing.JFrame("Teste Alterar Senha");
            frame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
            frame.add(new alterarSenha());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
