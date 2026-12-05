package Controller;

import Model.Funcionario;
import Persistence.FuncionarioDAO;

public class LoginController {
    
    private final FuncionarioDAO dao;

    public LoginController() {
        this.dao = new FuncionarioDAO();
    }
    
    public Funcionario entrar(String login, String senha) throws Exception {
        if (login == null || login.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o usuário");
        }
        
        if (senha == null || senha.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a senha.");
        }
        
        Funcionario funcionario = dao.autenticar(login.trim(), senha);
        
        if (funcionario == null) {
            throw new IllegalArgumentException("Usuário ou senha inválidos.");
        }
        
        return funcionario;
    }
    
    public Funcionario buscarPorLogin(String login) throws Exception {
        if (login == null || login.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o usuário para alterar a senha.");
        }
        
        Funcionario funcionario = dao.buscarPorLogin(login.trim());
        
        if (funcionario == null) {
            throw new IllegalArgumentException("Usuário não encontrado.");
        }
        
        return funcionario;
    }
    
    public void alterarSenha(Funcionario funcionario, String senhaAtual, String novaSenha, String confirmarSenha) throws Exception {
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionário inválido.");
        }
        
        if (senhaAtual == null || !senhaAtual.equals(funcionario.getSenha())) {
            throw new IllegalArgumentException("A senha atual está incorreta.");
        }
        
        if (novaSenha == null || novaSenha.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a nova senha.");
        }
        
        if (novaSenha.length() < 6) {
            throw new IllegalArgumentException("A nova senha deve ter pelo menos 6 caracteres.");
        }
        
        if (!novaSenha.equals(confirmarSenha)) {
            throw new IllegalArgumentException("A confirmação da senha não confere.");
        }
        
        if (novaSenha.equals(funcionario.getSenha())) {
            throw new IllegalArgumentException("A nova senha deve ser diferente da senha atual.");
        }
        
        dao.atualizarSenha(funcionario.getID(), novaSenha);
        
        funcionario.setSenha(novaSenha);
        funcionario.setPrimeiroAcesso(false);
    }
}
