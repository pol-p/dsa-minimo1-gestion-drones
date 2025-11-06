package manager;


import dto.DronAlmacenDTO;
import dto.PilotoIdDTO;
import dto.ReservaPlanDeVueloDTO;
import exceptions.DronEnAlmacenException;
import exceptions.DronNotFoundException;
import exceptions.IllegalTImeZoneForThePlanException;
import exceptions.PilotoNotFoundException;

import java.time.LocalDateTime;
import java.util.*;

import models.Dron;
import models.Piloto;
import models.PlanVuelo;
import org.apache.log4j.Logger;

public class DronManagerImpl implements DronManager {
    private static DronManager dm;
    private static final Logger LOGGER = Logger.getLogger(DronManagerImpl.class);
    //BASES DE DATOS
    private Map<String, Dron> mapaDrones;
    private Map<String, Piloto> mapaPilotos;
    private Stack<Dron> almacenDrones;
    private List<PlanVuelo> listaPlanesDeVuelo;

    private DronManagerImpl(){
        this.mapaDrones = new HashMap<>();
        this.mapaPilotos = new HashMap<>();
        this.almacenDrones = new Stack<>();
        this.listaPlanesDeVuelo = new ArrayList<>();
        LOGGER.info("manager.DronManagerImpl (Singleton) creado e inicializado.");
    }

    public static DronManager getInstance(){
        if(dm == null){
            LOGGER.info("Creando nueva instancia de manager.DronManagerImpl");
            dm = new DronManagerImpl();
        }
        return dm;
    }

    // (Helpers)

    private Dron getDronById(String idDron) throws DronNotFoundException {
        LOGGER.info("INICIO getDronById: id=" + idDron);

        Dron a = this.mapaDrones.get(idDron);
        if(a == null){
            // Log de error antes de lanzar la excepción
            LOGGER.error("ERROR en getAvioById: Avión no encontrado con ID: " + idDron);
            throw new DronNotFoundException(idDron);
        }

        if(this.almacenDrones.contains(a)){
            LOGGER.warn("EL dorn con ID: " + idDron + " se encuentra en el almacén.");
            throw new DronEnAlmacenException(a.getId());
        }

        LOGGER.info("FIN getAvioById: Dron encontrado.");
        return a;
    }

    private Piloto getPilotoById(String idPiloto) throws PilotoNotFoundException {
        LOGGER.info("INICIO getPilotoById: id=" + idPiloto);

        Piloto v = this.mapaPilotos.get(idPiloto);
        if (v == null){
            // Log de error antes de lanzar la excepción
            LOGGER.error("ERROR en getVolById: Piloto no encontrado con ID: " + idPiloto);
            throw new PilotoNotFoundException(idPiloto);
        }

        LOGGER.info("FIN getVolById: Piloto encontrado.");
        return v;
    }

    private void validarHorasPlanVuelo(ReservaPlanDeVueloDTO d) throws IllegalTImeZoneForThePlanException {
        LocalDateTime fechaInicio = d.getFechaInicio();
        long minutosDuracion = (long) (d.getDuracionHoras() * 60);
        LocalDateTime fechaFin = fechaInicio.plusMinutes(minutosDuracion);
        for (PlanVuelo reservaExistente : this.listaPlanesDeVuelo) {

            if (reservaExistente.getIdDron().equals(d.getIdDron()) ||
                    reservaExistente.getIdPiloto().equals(d.getIdPiloto())) {

                boolean solapa = fechaInicio.isBefore(reservaExistente.getFechaFin()) &&
                        reservaExistente.getFechaInicio().isBefore(fechaFin);

                if (solapa) {
                    LOGGER.error("Conflicto de agenda detectado con reserva: " + reservaExistente.toString());
                    throw new IllegalTImeZoneForThePlanException("Error en la reserva: conflicto de agenda detectado.");
                }
            }
        }
    }

    @Override
    public void addDron(Dron d) {
        LOGGER.info("Añadiendo dron --> " + d.toString());
        this.mapaDrones.put(d.getId(), new Dron(d.getId(), d.getNombre(), d.getFabricante(), d.getModelo()));
        LOGGER.info("Dron añadido correctamente.");
    }

    @Override
    public void addPiloto(Piloto p) {
        LOGGER.info("Añadiendo piloto --> " + p.toString());
        this.mapaPilotos.put(p.getId(), p);
        LOGGER.info("Piloto añadido correctamente.");
    }

    @Override
    public List<Dron> getListDronesSortedByHorasVuelo() {
        List<Dron> listaDronesSorted = new ArrayList<>(mapaDrones.values());
        listaDronesSorted.sort((d1, d2) -> Double.compare(d2.getHorasVuelo(), d1.getHorasVuelo()));
        return listaDronesSorted;
    }

    @Override
    public List<Piloto> getListPilotosSortedByHorasVuelo() {
        List<Piloto> listaPilotosSorted = new ArrayList<>(mapaPilotos.values());
        listaPilotosSorted.sort((p1, p2) -> Double.compare(p1.getHorasVuelo(), p2.getHorasVuelo()));
        return listaPilotosSorted;
    }

    @Override
    public void enviarDronAAlmacen(DronAlmacenDTO d) {
        LOGGER.info("Enviando dron a almacén: ID=" + d.getIdDron());
        Dron dronTmp = getDronById(d.getIdDron());
        this.almacenDrones.push(dronTmp);
        LOGGER.info("Dron enviado a almacén: " + dronTmp.toString());
    }

    @Override
    public Dron repararDron() {
        if(this.almacenDrones.isEmpty()) {
            LOGGER.warn("No hay drones en el almacén para reparar.");
            return null;
        }
        else {
            Dron dronReparado = this.almacenDrones.pop();
            LOGGER.info("Dron reparado y sacado del almacén: " + dronReparado.toString());
            return dronReparado;
        }
    }

    @Override
    public void añadirReservaPlanDeVuelo(ReservaPlanDeVueloDTO d) {
        LOGGER.info("Añadiendo reserva de plan de vuelo" + d.toString());
        Dron dronTmp = getDronById(d.getIdDron());
        Piloto pilotoTmp = getPilotoById(d.getIdPiloto());
        validarHorasPlanVuelo(d);
        Double tiempo = d.getDuracionHoras();

        PlanVuelo nuevoPlan = new PlanVuelo(d.getIdDron(), d.getIdPiloto(), d.getFechaInicio(), d.getDuracionHoras(), d.getPosOrigen(), d.getPosDestino());
        dronTmp.setHorasVuelo(dronTmp.getHorasVuelo() + tiempo);
        pilotoTmp.setHorasVuelo(pilotoTmp.getHorasVuelo() + tiempo);
        this.listaPlanesDeVuelo.add(nuevoPlan);

        LOGGER.info("Reserva de plan de vuelo añadida correctamente: " + nuevoPlan.toString());

    }


    @Override
    public List<PlanVuelo> getPlanesDeVueloToAPilot(PilotoIdDTO pid) {
        Piloto p = getPilotoById(pid.getIdPiloto());
        List<PlanVuelo> listaPiloto = new ArrayList<>();
        for (PlanVuelo v: this.listaPlanesDeVuelo){
            if(v.getIdPiloto().equals(p.getId())){
                listaPiloto.add(v);
            }
        }
        return listaPiloto;
    }

    @Override
    public List<PlanVuelo> getPlanesDeVueloToADron(String idDron) {
        Dron d = getDronById(idDron);
        List<PlanVuelo> listaDron = new ArrayList<>();
        for (PlanVuelo v: this.listaPlanesDeVuelo){
            if(v.getIdDron().equals(d.getId())){
                listaDron.add(v);
            }
        }
        return listaDron;
    }
}