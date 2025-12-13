package sistema;

import model.*;
import logger.*;
import proxy.*;
import observer.*;
import state.*;

import java.util.*;

public class Sistema {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Logger inicial
        SystemLogger logger = new SystemLogger(new ConsoleLog());
        List<Entrega> entregas = new ArrayList<>();
        SistemaProxy proxy = new SistemaProxy(entregas, logger);

        // === LOGIN DE USUARIO ===
        System.out.println("=== SISTEMA DE LICITACIONES ===");
        System.out.print("Ingrese su ID de usuario: ");
        String id = scanner.nextLine().trim();

        System.out.print("Ingrese su rol (ANALISTA / USUARIO): ");
        String rol = scanner.nextLine().trim().toUpperCase();

        User user = new User(id, rol);

        // Observadores
        ReporteObserver reporte = new ReporteObserver();
        AuditoriaObserver auditoria = new AuditoriaObserver();

        // === MENÚ PRINCIPAL ===
        while (true) {
            mostrarMenu(user);
            int opcion = leerOpcion();

            switch (opcion) {
                case 1: // Visualizar entregas
                    proxy.visualizarEntregas(user);
                    break;

                case 2: // Agregar entrega (solo analista)
                    if (user.isAnalyst()) {
                        Entrega nueva = crearEntrega();
                        nueva.addObserver(reporte);
                        nueva.addObserver(auditoria);
                        proxy.agregarEntrega(user, nueva);
                    } else {
                        System.out.println("Solo los analistas pueden agregar entregas.");
                    }
                    break;

                case 3: // Avanzar estado (solo analista)
                    if (user.isAnalyst()) {
                        System.out.print("Ingrese el key de la entrega a actualizar: ");
                        int key = leerOpcion();
                        proxy.avanzarEstadoEntrega(user, key);
                    } else {
                        System.out.println("Solo los analistas pueden modificar estados.");
                    }
                    break;

                case 4: // Salir
                    System.out.println("Gracias por usar el sistema.");
                    logger.setChannel(new FileLog("eventos.txt"));
                    logger.log("Usuario [" + user.getId() + "] cerró sesión.");
                    return;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    // --- Métodos auxiliares ---
    private static void mostrarMenu(User user) {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Visualizar entregas");
        if (user.isAnalyst()) {
            System.out.println("2. Agregar entrega");
            System.out.println("3. Avanzar estado de entrega");
        }
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static Entrega crearEntrega() {
        System.out.println("\n--- Nueva Entrega ---");
        System.out.print("Key de entrega: ");
        int key = leerOpcion();

        System.out.print("Nombre del proceso: ");
        String proceso = scanner.nextLine().trim();

        System.out.print("Nombre de la entidad: ");
        String entidad = scanner.nextLine().trim();

        System.out.print("Nombre del medicamento: ");
        String medicamento = scanner.nextLine().trim();

        System.out.print("Cantidad: ");
        int cantidad = leerOpcion();

        return new Entrega(key, proceso, entidad, medicamento, cantidad);
    }
}
