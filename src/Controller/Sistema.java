package Controller;

// Ponto  de acesso aos controllers da ClickOs.

public final class Sistema {

    private static final LoginController LOGIN = new LoginController();
    private static final ClienteController CLIENTES = new ClienteController();
    private static final EquipamentoController EQUIPAMENTOS = new EquipamentoController();
    private static final OrdemServicoController ORDENS = new OrdemServicoController();

    private Sistema() {
    }

    public static LoginController login() {
        return LOGIN;
    }

    public static ClienteController clientes() {
        return CLIENTES;
    }

    public static EquipamentoController equipamentos() {
        return EQUIPAMENTOS;
    }

    public static OrdemServicoController ordens() {
        return ORDENS;
    }
}
