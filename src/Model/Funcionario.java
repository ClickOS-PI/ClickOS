package Model;

public class Funcionario {
    
    private int id;
    private String nome;
    private String cpf;
    private String login;
    private String senha;
    private boolean primeiroAcesso;

    public Funcionario(int id, String nome, String cpf, String login, String senha, boolean primeiroAcesso) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.login = login;
        this.senha = senha;
        this.primeiroAcesso = primeiroAcesso;
    }
    
    public int getID() { return id; }
    public String getNome() { return nome; }
    public String getCPF() { return cpf; }
    public String getLogin() { return login; }
    public String getSenha() { return senha; }
    public boolean getPrimeiroAcesso() { return primeiroAcesso; }
    
    public void setID(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCPF(String cpf) { this.cpf = cpf; }
    public void setLogin(String login) { this.login = login; }
    public void setSenha(String senha) { this.senha = senha; }
    public void setPrimeiroAcesso(boolean primeiroAcesso) { this.primeiroAcesso = primeiroAcesso; }
}
