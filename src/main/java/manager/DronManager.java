package manager;


import dto.DronAlmacenDTO;
import dto.PilotoIdDTO;
import dto.ReservaPlanDeVueloDTO;
import models.Dron;
import models.Piloto;
import models.PlanVuelo;

import java.util.List;

public interface DronManager {
    public void addDron(Dron d);
    public void addPiloto(Piloto p);
    public List<Dron> getListDronesSortedByHorasVuelo();
    public List<Piloto> getListPilotosSortedByHorasVuelo();
    public void enviarDronAAlmacen(DronAlmacenDTO d);
    public Dron repararDron();
    public void añadirReservaPlanDeVuelo(ReservaPlanDeVueloDTO d);
    public List<PlanVuelo> getPlanesDeVueloToAPilot(PilotoIdDTO pid);
    public List<PlanVuelo> getPlanesDeVueloToADron(String idDron);


}
