package models;

import java.time.LocalDateTime;

public class PlanVuelo {
    private String idDron;
    private String idPiloto;
    private LocalDateTime fechaInicio;
    private Double duracionHoras;
    private String posOrigen;
    private String posDestino;
    private LocalDateTime fechaFin;

    public PlanVuelo() {
    }

    public PlanVuelo(String idDron, String idPiloto, LocalDateTime fechaInicio, Double duracionHoras, String posOrigen, String posDestino) {
        this.idDron = idDron;
        this.idPiloto = idPiloto;
        this.fechaInicio = fechaInicio;
        this.duracionHoras = duracionHoras;
        this.posOrigen = posOrigen;
        this.posDestino = posDestino;
        long minutosDuracion = (long) (duracionHoras * 60);
        this.fechaFin = fechaInicio.plusMinutes(minutosDuracion);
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

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }
}
