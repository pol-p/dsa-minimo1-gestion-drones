package dto;

public class DronAlmacenDTO {
    private String idDron;

    public DronAlmacenDTO() {
    }

    public DronAlmacenDTO(String idDron) {
        this.idDron = idDron;
    }

    public String getIdDron() {
        return idDron;
    }

    public void setIdDron(String idDron) {
        this.idDron = idDron;
    }

    @Override
    public String toString() {
        return "DronAlmacenDTO{" +
                "idDron='" + idDron + '\'' +
                '}';
    }
}
