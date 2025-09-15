package estados;

import modelo.Bicicleta;

public class Disponible implements EstadoBicicleta {
    @Override public void reservar(Bicicleta bici) { bici.setEstado(new Reservada()); }
    @Override public void iniciarUso(Bicicleta bici) {
        throw new IllegalStateException("No puedes iniciar uso: primero reserva la bicicleta.");
    }
    @Override public void finalizarUso(Bicicleta bici) { /* no aplica */ }
    @Override public void enviarMantenimiento(Bicicleta bici) { bici.setEstado(new EnMantenimiento()); }
    @Override public String nombre() { return "DISPONIBLE"; }
}
