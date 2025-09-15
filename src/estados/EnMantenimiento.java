package estados;

import modelo.Bicicleta;

public class EnMantenimiento implements EstadoBicicleta {
    @Override public void reservar(Bicicleta bici) {
        throw new IllegalStateException("No se puede reservar: bicicleta en mantenimiento.");
    }
    @Override public void iniciarUso(Bicicleta bici) {
        throw new IllegalStateException("No se puede usar: bicicleta en mantenimiento.");
    }
    @Override public void finalizarUso(Bicicleta bici) { /* no aplica */ }
    @Override public void enviarMantenimiento(Bicicleta bici) { /* ya está */ }
    @Override public String nombre() { return "MANTENIMIENTO"; }
}
