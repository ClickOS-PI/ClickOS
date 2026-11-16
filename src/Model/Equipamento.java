package Model;

public class Equipamento {
    private int codigoEquipamento;
    private String tipo;
    private String marca;
    private String modelo;
    private String numeroSerie;
    
    public Equipamento(int codigoEquipamento, String tipo, String marca, String modelo, String numeroSerie) {
        this.codigoEquipamento = codigoEquipamento;
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.numeroSerie = numeroSerie;
    }
    
    public int getCodigoEquipamento() {
        return codigoEquipamento;
    }
    
    public void setCodigoEquipamento(int codigoEquipamento) {
        this.codigoEquipamento = codigoEquipamento;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public String getNumeroSerie() {
        return numeroSerie;
    }
    
    public void setCodigoEquipamento(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }
}
