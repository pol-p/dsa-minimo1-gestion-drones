package models;

public class Piloto {
    private String id;
    private String nombre;
    private String apellidos;
    private Double horasVuelo;

    public Piloto() {
    }

    public Piloto(String id, String nombre, String apellidos) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.horasVuelo = 0.0;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public double getHorasVuelo() {
        return horasVuelo;
    }

    public void setHorasVuelo(Double horasVuelo) {
        this.horasVuelo = horasVuelo;
    }

    @Override
    public String toString() {
        return "Piloto{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", horasVuelo=" + horasVuelo +
                '}';
    }
}
