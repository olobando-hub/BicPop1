package estados;

import modelo.Bicicleta;

public interface EstadoBicicleta {
    void reservar(Bicicleta bici);
    void iniciarUso(Bicicleta bici);
    void finalizarUso(Bicicleta bici);
    void enviarMantenimiento(Bicicleta bici);
    String nombre();
}
