package Model;

public class Equipamento {
    private int codigoDoEquipamento;
    private String tipo;
    private String marca;
    private String modelo;
    private String numeroDeSerie;
    
    public Equipamento(String tipo, String marca, String modelo, 
            String numeroSerie) {
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.numeroDeSerie = numeroSerie;
    }
    
    public Equipamento(String tipo, String marca, String modelo) {
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
    }
    
    public int getCodigoDoEquipamento() { return codigoDoEquipamento; }
    public String getTipo() { return tipo; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getNumeroDeSerie() { return numeroDeSerie; }
    
    public void setCodigoDoEquipamento(int codigoDoEquipamento) { this.codigoDoEquipamento = codigoDoEquipamento; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setNumeroDeSerie(String numeroDeSerie) { this.numeroDeSerie = numeroDeSerie; }
    
    @Override
    public String toString() { return tipo + " " + marca + " " + modelo; }
}
