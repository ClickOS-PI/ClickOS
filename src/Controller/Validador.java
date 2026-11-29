package Controller;

import java.time.LocalDate;

public class Validador {

    static String obrigatorio(String texto, String mensagem) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(mensagem);
        }

        return texto.trim();
    }
    
    static void selecionado(Object objeto, String mensagem) {
        if (objeto == null) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    static String opcional(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return "";
        }

        return texto.trim();
    }

    static String somenteDigitos(String texto) {
        String resultado = "";

        for (int i = 0; i < texto.length(); i++) {
            if (Character.isDigit(texto.charAt(i)));
            resultado += texto.charAt(i);
        }

        return resultado;
    }

    static String somenteLetrasEDigitos(String texto) {
        String resultado = "";

        for (int i = 0; i < texto.length(); i++) {
            if (Character.isLetterOrDigit(texto.charAt(i))) {
                resultado += texto.charAt(i);
            }
        }

        return resultado.toUpperCase();
    }

    static boolean todosIguais(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) != texto.charAt(0)) {
                return false;
            }
        }

        return true;
    }

    static double lerValor(String texto, String campo) {
        String textoTemp = obrigatorio(texto, "Informe o " + campo + ".").replace("R$", "").trim();

        if (textoTemp.contains(",")) {
            textoTemp = textoTemp.replace(".", "").replace(",", ".");
        }

        double valor;

        try {
            valor = Double.parseDouble(textoTemp);
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("O " + campo + " deve ser maior que zero.");
        }
        
        return valor;
    }
    
    static LocalDate lerData(String texto, String campo) {
        String[] partes = texto.trim().split("/");
        
        if (partes.length != 3 || partes[2].length() != 4) {
            throw new IllegalArgumentException("Data inválida em " + campo + ". Use dd/mm/aaaa.");
        }
        
        try {
            return LocalDate.of(Integer.parseInt(partes[2]), Integer.parseInt(partes[1]), Integer.parseInt(partes[0]));
        } catch (Exception erro) {
            throw new IllegalArgumentException("Data inválida em " + campo + ". Use dd/mm/aaaa.");
        }
    }

}
