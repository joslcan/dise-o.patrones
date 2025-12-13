package observer;

import model.Entrega;

public interface EntregaEventObserver {
    void onEstadoCambiado(Entrega entrega);
}
