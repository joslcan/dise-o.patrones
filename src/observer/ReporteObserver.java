package observer;

import model.Entrega;

public class ReporteObserver implements EntregaEventObserver {
    @Override
    public void onEstadoCambiado(Entrega entrega) {
        System.out.println("[Reporte] La entrega " + entrega.getKeyEntrega() +
                " cambió a estado: " + entrega.getEstadoNombre());
    }
}
