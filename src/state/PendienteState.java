package state;

import model.Entrega;

public class PendienteState implements EstadoEntrega {
    @Override
    public void avanzar(Entrega entrega) {
        System.out.println("La entrega pasa de Pendiente a Realizada.");
        entrega.setEstado(new RealizadaState());
    }

    @Override
    public String getNombre() {
        return "Pendiente";
    }
}
