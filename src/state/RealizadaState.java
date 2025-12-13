package state;

import model.Entrega;

public class RealizadaState implements EstadoEntrega {
    @Override
    public void avanzar(Entrega entrega) {
        System.out.println("La entrega ya está realizada. No puede avanzar más.");
    }

    @Override
    public String getNombre() {
        return "Realizada";
    }
}
