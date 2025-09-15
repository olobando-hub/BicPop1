package pagos;

public class PagoEfectivo implements MetodoPago {
    @Override public boolean pagar(double monto) { return monto >= 0; } // Simulación
    @Override public String nombre() { return "Efectivo"; }
}
