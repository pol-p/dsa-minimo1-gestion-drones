package dto;

import java.time.LocalDateTime;

public class ReservaPlanDeVueloDTO {
    private String idDron;
    private String idPiloto;
    private LocalDateTime fechaInicio;
    private Double duracionHoras;
    private String posOrigen;
    private String posDestino;

    public ReservaPlanDeVueloDTO() {
    }

    public ReservaPlanDeVueloDTO(String idDron, String idPiloto, LocalDateTime fechaInicio, Double duracionHoras, String posOrigen, String posDestino) {
        this.idDron = idDron;
        this.idPiloto = idPiloto;
        this.fechaInicio = fechaInicio;
        this.duracionHoras = duracionHoras;
        this.posOrigen = posOrigen;
        this.posDestino = posDestino;
    }

    public String getIdDron() {
        return idDron;
    }

    public void setIdDron(String idDron) {
        this.idDron = idDron;
    }

    public String getIdPiloto() {
        return idPiloto;
    }

    public void setIdPiloto(String idPiloto) {
        this.idPiloto = idPiloto;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(Double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public String getPosOrigen() {
        return posOrigen;
    }

    public void setPosOrigen(String posOrigen) {
        this.posOrigen = posOrigen;
    }

    public String getPosDestino() {
        return posDestino;
    }

    public void setPosDestino(String posDestino) {
        this.posDestino = posDestino;
    }

    @Override
    public String toString() {
        return "ReservaPlanDeVueloDTO{" +
                "idDron='" + idDron + '\'' +
                ", idPiloto='" + idPiloto + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", duracionHoras=" + duracionHoras +
                ", posOrigen='" + posOrigen + '\'' +
                ", posDestino='" + posDestino + '\'' +
                '}';
    }
}
