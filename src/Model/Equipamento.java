package Model;

public class Equipamento {
    private int codigoEquipamento;
    private String tipo;
    private String marca;
    private String modelo;
    private String numeroSerie;
    
    public Equipamento(String tipo, String marca, String modelo, 
            String numeroSerie) {
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.numeroSerie = numeroSerie;
    }
    
    public Equipamento(String tipo, String marca, String modelo) {
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
    }
    
    public String getTipo() { return tipo; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getNumeroSerie() { return numeroSerie; }
    
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setMarca(String marca) { this.tipo = marca; }
    public void setModelo(String modelo) { this.tipo = modelo; }
    public void setNumeroSerie(String numeroSerie) { this.tipo = numeroSerie; }
    
    @Override
    public String toString() { return tipo + " " + marca + " " + modelo; }
}
