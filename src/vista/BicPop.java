package vista;

import modelo.BicicletaFactory;
import modelo.Bicicleta;
import modelo.TipoBicicleta;
import pagos.MetodoPago;
import pagos.PagoEfectivo;
import pagos.PagoTarjeta;
import pagos.PagoTransferencia;
import pagos.ProcesadorDePagos;

import java.util.*;

/**
 * ConsolaSimulacion
 * -----------------
 * Menú interactivo para:
 * 1) Probar FACTORY METHOD creando bicicletas por tipo.
 * 2) Probar STATE cambiando estados de una bicicleta seleccionada por QR.
 * 3) Probar STRATEGY procesando pagos con el método elegido.
 *
 * Sencillo y 100% académico (NetBeans / Java).
 */
public class BicPop {

    private final Scanner sc = new Scanner(System.in);
    private final Map<String, Bicicleta> bicicletasPorQR = new LinkedHashMap<>(); // almacenamiento en memoria

    public static void main(String[] args) {
        new BicPop().run();
    }

    private void run() {
        String opcion;
        do {
            mostrarMenu();
            opcion = sc.nextLine().trim();
            try {
                switch (opcion) {
                    case "1": crearBicicletaFactory(); break;
                    case "2": listarBicicletas(); break;
                    case "3": simularState(); break;
                    case "4": simularStrategy(); break;
                    case "5": System.out.println("Saliendo... ¡Hasta luego!"); break;
                    default:  System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("⚠️  Error: " + e.getMessage());
            }
            System.out.println();
        } while (!"5".equals(opcion));
    }

    // ---------------- Menú principal ----------------
    private void mostrarMenu() {
        System.out.println("====================================");
        System.out.println("   BicPop – Simulación de patrones  ");
        System.out.println("====================================");
        System.out.println("1) FACTORY: Crear bicicleta por tipo");
        System.out.println("2) Listar bicicletas");
        System.out.println("3) STATE: Cambiar estado de una bicicleta");
        System.out.println("4) STRATEGY: Procesar un pago");
        System.out.println("5) Salir");
        System.out.print("Elige una opción: ");
    }

    // ============= FACTORY METHOD =============
    /**
     * FACTORY:
     * - Pide al usuario el tipo (MECANICA/ELECTRICA) y el código QR.
     * - Crea la instancia con BicicletaFactory.
     * - La guarda en memoria (map por QR) para usarla en STATE luego.
     */
    private void crearBicicletaFactory() {
        System.out.println("\n--- Crear bicicleta (Factory Method) ---");
        System.out.print("Tipo (MECANICA / ELECTRICA): ");
        String tipoStr = sc.nextLine().trim().toUpperCase();

        TipoBicicleta tipo = TipoBicicleta.valueOf(tipoStr); // lanza excepción si no coincide

        System.out.print("Código QR (único): ");
        String qr = sc.nextLine().trim();

        if (bicicletasPorQR.containsKey(qr)) {
            System.out.println("Ya existe una bicicleta con ese QR. Intenta con otro.");
            return;
        }

        Bicicleta bici = BicicletaFactory.crear(tipo, qr);
        bicicletasPorQR.put(qr, bici);
        System.out.println("✅ Bicicleta creada: " + bici);
    }

    private void listarBicicletas() {
        System.out.println("\n--- Listado de bicicletas ---");
        if (bicicletasPorQR.isEmpty()) {
            System.out.println("No hay bicicletas creadas. Usa la opción 1 primero.");
            return;
        }
        bicicletasPorQR.values().forEach(b -> System.out.println("• " + b));
    }

    // ============= STATE =============
    /**
     * STATE:
     * - El usuario elige la bicicleta por su QR.
     * - Elige una acción: reservar / iniciar uso / finalizar uso / mantenimiento.
     * - Se ejecuta el método delegado al estado actual (patrón State).
     */
    private void simularState() {
        System.out.println("\n--- Simular STATE (estados de bicicleta) ---");

        if (bicicletasPorQR.isEmpty()) {
            System.out.println("No hay bicicletas. Primero crea una con la opción 1.");
            return;
        }

        String qr = pedirQRExistente();
        if (qr == null) return;

        Bicicleta bici = bicicletasPorQR.get(qr);
        System.out.println("Bicicleta seleccionada: " + bici);

        // Submenú de acciones de estado
        System.out.println("Acciones disponibles:");
        System.out.println("  a) Reservar");
        System.out.println("  b) Iniciar uso");
        System.out.println("  c) Finalizar uso");
        System.out.println("  d) Enviar a mantenimiento");
        System.out.print("Elige acción (a/b/c/d): ");
        String acc = sc.nextLine().trim().toLowerCase();

        try {
            switch (acc) {
                case "a": bici.reservar(); break;
                case "b": bici.iniciarUso(); break;
                case "c": bici.finalizarUso(); break;
                case "d": bici.enviarMantenimiento(); break;
                default: System.out.println("Acción inválida."); return;
            }
            System.out.println("✅ Estado actualizado: " + bici.getNombreEstado());
        } catch (Exception e) {
            System.out.println("⚠️  No se pudo realizar la acción: " + e.getMessage());
        }
    }

    private String pedirQRExistente() {
        System.out.print("Ingresa el QR de la bicicleta: ");
        String qr = sc.nextLine().trim();
        if (!bicicletasPorQR.containsKey(qr)) {
            System.out.println("No existe una bicicleta con ese QR.");
            return null;
        }
        return qr;
    }

    // ============= STRATEGY =============
    /**
     * STRATEGY:
     * - El usuario elige el método de pago (efectivo/transferencia/tarjeta).
     * - Ingresa un monto.
     * - ProcesadorPagos usa la estrategia seleccionada.
     */
    private void simularStrategy() {
        System.out.println("\n--- Simular STRATEGY (métodos de pago) ---");

        MetodoPago metodo = elegirMetodoPagoInteractivo();
        if (metodo == null) return;

        double monto = pedirMonto();
        if (monto < 0) {
            System.out.println("El monto no puede ser negativo.");
            return;
        }

        ProcesadorDePagos procesador = new ProcesadorDePagos(metodo);
        boolean ok = procesador.procesar(monto);

        System.out.println("Resultado del pago:");
        System.out.println("  Método: " + procesador.metodoActual());
        System.out.println("  Monto : " + monto);
        System.out.println("  Aprobado: " + ok);

        // BONUS: cambiar estrategia "al vuelo"
        System.out.print("¿Quieres cambiar el método y volver a intentar? (s/n): ");
        String resp = sc.nextLine().trim().toLowerCase();
        if ("s".equals(resp)) {
            MetodoPago otro = elegirMetodoPagoInteractivo();
            if (otro != null) {
                procesador.setMetodo(otro);
                double nuevoMonto = pedirMonto();
                boolean ok2 = procesador.procesar(nuevoMonto);
                System.out.println("  → Nuevo método: " + procesador.metodoActual());
                System.out.println("  → Nuevo monto  : " + nuevoMonto);
                System.out.println("  → Aprobado     : " + ok2);
            }
        }
    }

    private MetodoPago elegirMetodoPagoInteractivo() {
        System.out.println("Elige método de pago:");
        System.out.println("  1) Efectivo");
        System.out.println("  2) Transferencia");
        System.out.println("  3) Tarjeta");
        System.out.print("Opción: ");
        String op = sc.nextLine().trim();

        switch (op) {
            case "1": return new PagoEfectivo();
            case "2": return new PagoTransferencia();
            case "3": return new PagoTarjeta();
            default:
                System.out.println("Opción inválida.");
                return null;
        }
    }

    private double pedirMonto() {
        System.out.print("Ingresa el monto: ");
        String linea = sc.nextLine().trim().replace(",", ".");
        try {
            return Double.parseDouble(linea);
        } catch (NumberFormatException e) {
            System.out.println("Monto inválido.");
            return -1;
        }
    }
}
