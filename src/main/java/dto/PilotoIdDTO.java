package dto;

public class PilotoIdDTO {
    private String idPiloto;

    public PilotoIdDTO() {
    }
    public PilotoIdDTO(String idPiloto) {
        this.idPiloto = idPiloto;
    }

    public String getIdPiloto() {
        return idPiloto;
    }

    public void setIdPiloto(String idPiloto) {
        this.idPiloto = idPiloto;
    }

    @Override
    public String toString() {
        return "PilotoIdDTO{" +
                "idPiloto='" + idPiloto + '\'' +
                '}';
    }
}
