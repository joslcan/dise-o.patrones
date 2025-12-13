package command;

import proxy.SistemaProxy;
import model.User;
import model.Entrega;

public class IngresarDatosCommand implements Command {
    private SistemaProxy proxy;
    private User user;
    private Entrega entrega;

    public IngresarDatosCommand(SistemaProxy proxy, User user, Entrega entrega) {
        this.proxy = proxy;
        this.user = user;
        this.entrega = entrega;
    }

    @Override
    public void execute() {
        proxy.agregarEntrega(user, entrega);
    }
}
