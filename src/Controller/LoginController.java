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

    public Funcionario buscarPorCpf(String cpf) throws Exception {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o CPF para recuperar a senha.");
        }

        String cpfLimpo = cpf.replaceAll("\\D", "");
        if (cpfLimpo.length() != 11) {
            throw new IllegalArgumentException("Informe um CPF válido com 11 dígitos.");
        }

        Funcionario funcionario = dao.buscarPorCpf(cpfLimpo);

        if (funcionario == null) {
            throw new IllegalArgumentException("Nenhum funcionário encontrado com este CPF.");
        }

        return funcionario;
    }

    public void recuperarSenha(Funcionario funcionario, String novaSenha, String confirmarSenha) throws Exception {
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionário inválido.");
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
