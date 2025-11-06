package exceptions;

public class DronEnAlmacenException extends RuntimeException {
    public DronEnAlmacenException(String idDron) {
        super("El dron con id --> " + idDron + " se encuentra en el almacen.");
    }
}
