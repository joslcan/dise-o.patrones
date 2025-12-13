package model;

import state.EstadoEntrega;
import state.PendienteState;
import observer.EntregaEventObserver;
import observer.EntregaEventNotifier;

public class Entrega {
    private int keyEntrega;
    private String nomProceso;
    private String nomEntidad;
    private String nomMedicamento;
    private int cantidad;

    private EstadoEntrega estado; // patrón State
    private EntregaEventNotifier notifier = new EntregaEventNotifier();

    public Entrega(int keyEntrega, String nomProceso, String nomEntidad, String nomMedicamento, int cantidad) {
        this.keyEntrega = keyEntrega;
        this.nomProceso = nomProceso;
        this.nomEntidad = nomEntidad;
        this.nomMedicamento = nomMedicamento;
        this.cantidad = cantidad;
        this.estado = new PendienteState(); // estado inicial
    }

    public int getKeyEntrega() { return keyEntrega; }
    public String getNomProceso() { return nomProceso; }
    public String getNomEntidad() { return nomEntidad; }
    public String getNomMedicamento() { return nomMedicamento; }
    public int getCantidad() { return cantidad; }

    public String getEstadoNombre() { return estado.getNombre(); }

    // Avanzar estado usando patrón State
    public void avanzarEstado() {
        estado.avanzar(this);
        notifier.notifyEstadoCambiado(this);
    }

    public void setEstado(EstadoEntrega nuevoEstado) {
        this.estado = nuevoEstado;
    }

    // Métodos para manejar observadores
    public void addObserver(EntregaEventObserver obs) {
        notifier.addObserver(obs);
    }

    public void removeObserver(EntregaEventObserver obs) {
        notifier.removeObserver(obs);
    }
}
