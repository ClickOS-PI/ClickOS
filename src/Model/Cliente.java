package Model;

import Controller.NumeroIncorretoException;

public class Cliente {

    protected int codigoCliente;
    protected int ddd;
    protected String numero;
    private String telefone;
    
    public Cliente(int codigoCliente, int ddd, String numero) throws NumeroIncorretoException {
        this.codigoCliente = codigoCliente;
        this.ddd = ddd;
        this.numero = numero;
        this.telefone = construtorTelefone(ddd, numero);
    }
    
    public int getCodigoCliente() {
        return codigoCliente;
    }
    
    public void setCodigoCliente(int codigoCliente) {
        this.codigoCliente = codigoCliente;
    }
    
    public String getTelefone() {
        return telefone;
    }
    
    public void setDdd(int ddd) {
        this.ddd = ddd;
    }
    
    public void setNumero(String numero) {
        this.numero = numero;
    }

    protected String construtorTelefone(int ddd, String numero) throws NumeroIncorretoException {
        String dddS = String.valueOf(ddd);

        String mensagemErro = "O número informado não se encontra no padrão necessário (9XXXXXXXX). \nPor favor informe um novo número!";

        if (numero == null || numero.length() != 9 || !numero.startsWith("9")) {
            throw new NumeroIncorretoException(mensagemErro);
        }

        try {
            String num1 = numero.substring(0, 1);
            String num2 = numero.substring(1, 5);
            String num3 = numero.substring(5);

            telefone = "(" + dddS + ") " + num1 + " " + num2 + "-" + num3;
            return telefone;
        } catch (StringIndexOutOfBoundsException e) {
            throw new NumeroIncorretoException(mensagemErro);
        }
    }
}
