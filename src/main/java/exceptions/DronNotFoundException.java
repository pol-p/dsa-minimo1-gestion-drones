package exceptions;

public class DronNotFoundException extends RuntimeException{
    public DronNotFoundException(String idDron){
        super("[!] Dron no encontrado con id --> " + idDron + " [!]");
    }
}
