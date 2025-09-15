package estados;

import modelo.Bicicleta;

public class EnUso implements EstadoBicicleta {
    @Override public void reservar(Bicicleta bici) { /* no aplica */ }
    @Override public void iniciarUso(Bicicleta bici) { /* ya en uso */ }
    @Override public void finalizarUso(Bicicleta bici) { bici.setEstado(new Disponible()); }
    @Override public void enviarMantenimiento(Bicicleta bici) { bici.setEstado(new EnMantenimiento()); }
    @Override public String nombre() { return "EN_USO"; }
}
