
package modelo;

import estados.Disponible;
import estados.EstadoBicicleta;

public abstract class Bicicleta {
    private String id;
    private TipoBicicleta tipo;
    private String codigoQR;
    private EstadoBicicleta estado = new Disponible(); // estado inicial

    protected Bicicleta(String id, TipoBicicleta tipo, String codigoQR) {
        this.id = id;
        this.tipo = tipo;
        this.codigoQR = codigoQR;
    }

    // Delegamos en el estado actual:
    public void reservar() { estado.reservar(this); }
    public void iniciarUso() { estado.iniciarUso(this); }
    public void finalizarUso() { estado.finalizarUso(this); }
    public void enviarMantenimiento() { estado.enviarMantenimiento(this); }

    // Getters / setters básicos:
    public String getId() { return id; }
    public TipoBicicleta getTipo() { return tipo; }
    public String getCodigoQR() { return codigoQR; }
    public String getNombreEstado() { return estado.nombre(); }
    public void setEstado(EstadoBicicleta nuevo) { this.estado = nuevo; }

    @Override
    public String toString() {
        return "Bicicleta{tipo=" + tipo + ", qr=" + codigoQR + ", estado=" + getNombreEstado() + "}";
    }
}
