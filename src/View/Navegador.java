package View;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Window;
import java.util.ArrayDeque;
import java.util.Deque;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

//Central de navegação ClickOs.
//começa em telaLogin -> Navegador.abrirSistema(...).
public final class Navegador {

    private static menuInterativo menu;
    private static JPanel telaAtual;
    private static final Deque<JPanel> historico = new ArrayDeque<>();

    private Navegador() {
    }

    /**
     * Chamado pelo login: abre a janela principal (menu + conteúdo) e fecha o
     * login.
     */
    public static void abrirSistema(Window login) {
        JFrame janela = new JFrame("ClickOs");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        menu = new menuInterativo();
        janela.setContentPane(menu);
        janela.setMinimumSize(new Dimension(1000, 600));
        janela.setSize(1200, 700);
        janela.setLocationRelativeTo(null);
        janela.setExtendedState(JFrame.MAXIMIZED_BOTH);

        irPara(new painelAtendimento());
        janela.setVisible(true);

        if (login != null) {
            login.dispose();
        }
    }

    public static void irPara(JPanel tela) {
        historico.clear();
        mostrar(tela);
    }

    public static void abrir(JPanel tela) {
        if (telaAtual != null) {
            historico.push(telaAtual);
        }
        mostrar(tela);
    }

    public static void voltar() {
        if (historico.isEmpty()) {
            irPara(new painelAtendimento());
        } else {
            mostrar(historico.pop());
        }
    }

    public static void emDesenvolvimento(Component pai, String nomeDaTela) {
        JOptionPane.showMessageDialog(pai,
                "A tela \"" + nomeDaTela + "\" ainda não foi criada.",
                "ClickOs", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void abrirAlterarSenha(Window dono) {
        JDialog dialogo = new JDialog(dono, "Alterar senha", java.awt.Dialog.ModalityType.APPLICATION_MODAL);
        dialogo.setContentPane(new alterarSenha());
        dialogo.setResizable(false);
        dialogo.pack();
        dialogo.setLocationRelativeTo(dono);
        dialogo.setVisible(true);
    }

    private static void mostrar(JPanel tela) {
        if (menu == null) {
            // acontece se alguém rodar uma tela sozinha (Run File) em vez de iniciar pela telaLogin
            JOptionPane.showMessageDialog(null,
                    "A navegação só funciona quando o sistema é iniciado pela telaLogin.",
                    "ClickOs", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        telaAtual = tela;
        menu.mostrarTela(tela);
    }
}
