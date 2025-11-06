package exceptions;

public class PilotoNotFoundException extends RuntimeException {
    public PilotoNotFoundException(String idPiloto) {
        super("El Piloto con id --> " + idPiloto + "No existe" );
    }
}
