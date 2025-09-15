package estados;

import modelo.Bicicleta;

public class Reservada implements EstadoBicicleta {
    @Override public void reservar(Bicicleta bici) { /* ya reservada */ }
    @Override public void iniciarUso(Bicicleta bici) { bici.setEstado(new EnUso()); }
    @Override public void finalizarUso(Bicicleta bici) { bici.setEstado(new Disponible()); }
    @Override public void enviarMantenimiento(Bicicleta bici) { bici.setEstado(new EnMantenimiento()); }
    @Override public String nombre() { return "RESERVADA"; }
}
