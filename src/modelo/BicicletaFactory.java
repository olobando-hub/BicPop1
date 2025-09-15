package modelo;

import java.util.UUID;


public class BicicletaFactory {

    public static Bicicleta crear(TipoBicicleta tipo, String codigoQR) {
        String id = UUID.randomUUID().toString();
        switch (tipo) {
            case MECANICA:  return new BicicletaMecanica(id, codigoQR);
            case ELECTRICA: return new BicicletaElectrica(id, codigoQR);
            default: throw new IllegalArgumentException("Tipo de bicicleta no soportado.");
        }
    }
}
