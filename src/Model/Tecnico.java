package Model;

public class Tecnico {
    private int codigoDoTecnico;
    private String nomeCompleto;
    private String cargo;

    public Tecnico(String nomeCompleto, String cargo) {
        this.nomeCompleto = nomeCompleto;
        this.cargo = cargo;
    }
    
    public int getCodigoDoTecnico() { return codigoDoTecnico; }
    public String getNomeCompleto() { return nomeCompleto; }
    public String getCargo() { return cargo; }
    
    public void setCodigoDoTecnico(int codigoDoTecnico) { this.codigoDoTecnico = codigoDoTecnico; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    
    @Override
    public String toString() { return nomeCompleto; }
}
