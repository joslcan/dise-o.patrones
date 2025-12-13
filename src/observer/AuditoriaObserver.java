package observer;

import model.Entrega;

public class AuditoriaObserver implements EntregaEventObserver {
    @Override
    public void onEstadoCambiado(Entrega entrega) {
        System.out.println("[Auditoría] Se registró el cambio de estado en la entrega " + entrega.getKeyEntrega());
    }
}
