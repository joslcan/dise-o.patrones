package observer;

import model.Entrega;
import java.util.ArrayList;
import java.util.List;

public class EntregaEventNotifier {
    private List<EntregaEventObserver> observers = new ArrayList<>();

    public void addObserver(EntregaEventObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(EntregaEventObserver observer) {
        observers.remove(observer);
    }

    public void notifyEstadoCambiado(Entrega entrega) {
        for (EntregaEventObserver obs : observers) {
            obs.onEstadoCambiado(entrega);
        }
    }
}
