package proxy;

import model.User;
import model.Entrega;
import logger.SystemLogger;

import java.util.List;

public class SistemaProxy {
    private List<Entrega> entregas;
    private SystemLogger logger;

    public SistemaProxy(List<Entrega> entregas, SystemLogger logger) {
        this.entregas = entregas;
        this.logger = logger;
    }

    // Agregar entrega
    public void agregarEntrega(User user, Entrega entrega) {
        if (user.isAnalyst()) {
            entregas.add(entrega);
            logger.log("Entrega agregada por analista [" + user.getId() + "]: " + entrega.getNomProceso());
        } else {
            logger.log("Acceso denegado: usuario [" + user.getId() + "] intentó agregar entrega.");
            System.out.println("No tienes permisos para agregar entregas.");
        }
    }

    //  Visualizar entregas
    public void visualizarEntregas(User user) {
        logger.log("Usuario [" + user.getId() + "] visualizó entregas.");

        if (entregas.isEmpty()) {
            System.out.println("No hay entregas registradas en el sistema.");
            return;
        }

        for (Entrega e : entregas) {
            System.out.println("Entrega " + e.getKeyEntrega() +
                    " | Proceso: " + e.getNomProceso() +
                    " | Entidad: " + e.getNomEntidad() +
                    " | Medicamento: " + e.getNomMedicamento() +
                    " | Cantidad: " + e.getCantidad() +
                    " | Estado: " + e.getEstadoNombre());
        }
    }

    // --- Avanzar estado de entrega (solo analistas) ---
    public void avanzarEstadoEntrega(User user, int keyEntrega) {
        if (!user.isAnalyst()) {
            logger.log("Acceso denegado: usuario [" + user.getId() + "] intentó modificar estado.");
            System.out.println("No tienes permisos para modificar entregas.");
            return;
        }

        for (Entrega e : entregas) {
            if (e.getKeyEntrega() == keyEntrega) {
                String estadoAntes = e.getEstadoNombre();
                e.avanzarEstado(); // usa patrón State
                String estadoDespues = e.getEstadoNombre();

                logger.log("Estado de entrega [" + keyEntrega + "] cambiado por [" + user.getId() + "] de " +
                        estadoAntes + " a " + estadoDespues);
                System.out.println("✓ Estado actualizado: " + estadoAntes + " → " + estadoDespues);
                return;
            }
        }

        System.out.println("Entrega con key " + keyEntrega + " no encontrada.");
    }
}
