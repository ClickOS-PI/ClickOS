package Controller;

public class LoginController {

    private final String usuario = "admin";
    private String senha = "admin";

    public boolean autenticar(String usuarioDigitado, String senhaDigitada) {
        return usuario.equalsIgnoreCase(usuarioDigitado) && senha.equals(senhaDigitada);
    }

    public void alterarSenha(String atual, String nova, String confirmacao) {
        if (atual.isEmpty() || nova.isEmpty() || confirmacao.isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos.");
        }
        if (!senha.equals(atual)) {
            throw new IllegalArgumentException("A senha atual está incorreta.");
        }
        if (!nova.equals(confirmacao)) {
            throw new IllegalArgumentException("A confirmação não é igual à nova senha.");
        }
        if (nova.length() < 4) {
            throw new IllegalArgumentException("A nova senha precisa ter pelo menos 4 caracteres.");
        }
        senha = nova;
    }
}
