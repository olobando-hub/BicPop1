package pagos;

public class PagoTransferencia implements MetodoPago {
    @Override public boolean pagar(double monto) { return monto >= 0; }
    @Override public String nombre() { return "Transferencia"; }
}
