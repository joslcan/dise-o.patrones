package state;

import model.Entrega;

public interface EstadoEntrega {
    void avanzar(Entrega entrega);   // pasar al siguiente estado
    String getNombre();
}
