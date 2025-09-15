package pagos;

public class ProcesadorDePagos {
    private MetodoPago metodo;

    public ProcesadorDePagos(MetodoPago metodo) {
        this.metodo = metodo;
    }

    public void setMetodo(MetodoPago metodo) { this.metodo = metodo; }
    public String metodoActual() { return metodo.nombre(); }

    public boolean procesar(double monto) {
        System.out.println("Procesando pago por " + monto + " con método: " + metodo.nombre());
        return metodo.pagar(monto);
    }
}
