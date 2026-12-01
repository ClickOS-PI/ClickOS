package Controller;

import Model.Equipamento;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EquipamentoController {

    private final List<Equipamento> equipamentos = new ArrayList<>();
    private int proximoCodigo = 1;

    public Equipamento cadastrar(String tipo, String marca, String modelo, String numeroSerie) {
        if (tipo.isBlank()) {
            throw new IllegalArgumentException("O campo Tipo é obrigatório.");
        }
        if (marca.isBlank()) {
            throw new IllegalArgumentException("O campo Marca é obrigatório.");
        }
        if (modelo.isBlank()) {
            throw new IllegalArgumentException("O campo Modelo é obrigatório.");
        }
        Equipamento e = new Equipamento(tipo.trim(), marca.trim(), modelo.trim(), numeroSerie.trim());
        e.setCodigoDoEquipamento(proximoCodigo++);
        equipamentos.add(e);
        return e;
    }

    public List<Equipamento> listar() {
        return Collections.unmodifiableList(equipamentos);
    }
}
