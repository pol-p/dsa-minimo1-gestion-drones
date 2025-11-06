package services;

import dto.DronAlmacenDTO;
import dto.PilotoIdDTO;
import dto.ReservaPlanDeVueloDTO;
import exceptions.DronEnAlmacenException;
import exceptions.DronNotFoundException;
import exceptions.IllegalTImeZoneForThePlanException;
import exceptions.PilotoNotFoundException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.*;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import manager.DronManager;
import manager.DronManagerImpl;
import models.Dron;
import models.Piloto;
import models.PlanVuelo;

import java.util.List;

@Api(value = "/drones", description = "Endpoint to Drone Management Services")
@Path("/drones")
public class FlightManagerService {
    private DronManager fm;

    public FlightManagerService(){
        this.fm = DronManagerImpl.getInstance();
    }

    // ENDPOINTS DE DRONES

    @POST
    @Path("/dron")
    @ApiOperation(value = "Añadir un nuevo dron", notes = "Añade un nuevo dron al sistema con su identificador, nombre, fabricante y modelo")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Dron añadido correctamente", response = Dron.class),
            @ApiResponse(code = 500, message = "Error interno del servidor")
    })
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addDron(Dron dron) {
        try {
            fm.addDron(dron);
            return Response.status(201).entity(dron).build();
        } catch (Exception e) {
            return Response.status(500).entity("Error al añadir el dron: " + e.getMessage()).build();
        }
    }

    @GET
    @Path("/drones")
    @ApiOperation(value = "Listado de drones ordenado por horas de vuelo",
                  notes = "Retorna una lista de todos los drones ordenados descendentemente por horas de vuelo")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = Dron.class, responseContainer = "List"),
            @ApiResponse(code = 500, message = "Error interno del servidor")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getListDronesSortedByHorasVuelo() {
        try {
            List<Dron> listaDrones = fm.getListDronesSortedByHorasVuelo();
            GenericEntity<List<Dron>> entity = new GenericEntity<List<Dron>>(listaDrones) {};
            return Response.status(200).entity(entity).build();
        } catch (Exception e) {
            return Response.status(500).entity("Error al obtener la lista de drones: " + e.getMessage()).build();
        }
    }

    @GET
    @Path("/drones/{idDron}/planes")
    @ApiOperation(value = "Listado de planes de vuelo de un dron",
                  notes = "Retorna todos los planes de vuelo asignados a un dron específico")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = PlanVuelo.class, responseContainer = "List"),
            @ApiResponse(code = 404, message = "Dron no encontrado"),
            @ApiResponse(code = 500, message = "Error interno del servidor")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPlanesDeVueloDeUnDron(@PathParam("idDron") String idDron) {
        try {
            List<PlanVuelo> planesDron = fm.getPlanesDeVueloToADron(idDron);
            GenericEntity<List<PlanVuelo>> entity = new GenericEntity<List<PlanVuelo>>(planesDron) {};
            return Response.status(200).entity(entity).build();
        } catch (DronNotFoundException e) {
            return Response.status(404).entity("Error: " + e.getMessage()).build();
        } catch (Exception e) {
            return Response.status(500).entity("Error al obtener los planes de vuelo: " + e.getMessage()).build();
        }
    }

    // ENDPOINTS DE PILOTOS

    @POST
    @Path("/piloto")
    @ApiOperation(value = "Añadir un nuevo piloto", notes = "Añade un nuevo piloto al sistema con su identificador, nombre y apellidos")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Piloto añadido correctamente", response = Piloto.class),
            @ApiResponse(code = 500, message = "Error interno del servidor")
    })
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addPiloto(Piloto piloto) {
        try {
            fm.addPiloto(piloto);
            return Response.status(201).entity(piloto).build();
        } catch (Exception e) {
            return Response.status(500).entity("Error al añadir el piloto: " + e.getMessage()).build();
        }
    }

    @GET
    @Path("/pilotos")
    @ApiOperation(value = "Listado de pilotos ordenado por horas de vuelo",
                  notes = "Retorna una lista de todos los pilotos ordenados ascendentemente por horas de vuelo")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = Piloto.class, responseContainer = "List"),
            @ApiResponse(code = 500, message = "Error interno del servidor")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response getListPilotosSortedByHorasVuelo() {
        try {
            List<Piloto> listaPilotos = fm.getListPilotosSortedByHorasVuelo();
            GenericEntity<List<Piloto>> entity = new GenericEntity<List<Piloto>>(listaPilotos) {};
            return Response.status(200).entity(entity).build();
        } catch (Exception e) {
            return Response.status(500).entity("Error al obtener la lista de pilotos: " + e.getMessage()).build();
        }
    }

    @POST
    @Path("/pilotos/planes")
    @ApiOperation(value = "Listado de planes de vuelo de un piloto",
                  notes = "Retorna todos los planes de vuelo asignados a un piloto específico")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = PlanVuelo.class, responseContainer = "List"),
            @ApiResponse(code = 404, message = "Piloto no encontrado"),
            @ApiResponse(code = 500, message = "Error interno del servidor")
    })
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPlanesDeVueloDeUnPiloto(PilotoIdDTO pilotoIdDTO) {
        try {
            List<PlanVuelo> planesPiloto = fm.getPlanesDeVueloToAPilot(pilotoIdDTO);
            GenericEntity<List<PlanVuelo>> entity = new GenericEntity<List<PlanVuelo>>(planesPiloto) {};
            return Response.status(200).entity(entity).build();
        } catch (PilotoNotFoundException e) {
            return Response.status(404).entity("Error: " + e.getMessage()).build();
        } catch (Exception e) {
            return Response.status(500).entity("Error al obtener los planes de vuelo: " + e.getMessage()).build();
        }
    }

    // ENDPOINTS DE ALMACÉN

    @POST
    @Path("/almacen/guardar")
    @ApiOperation(value = "Guardar un dron en el almacén para mantenimiento",
                  notes = "Envía un dron al almacén para realizar tareas de mantenimiento. Los drones se almacenan en el fondo (estructura LIFO)")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Dron enviado al almacén correctamente"),
            @ApiResponse(code = 404, message = "Dron no encontrado"),
            @ApiResponse(code = 500, message = "Error interno del servidor")
    })
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response enviarDronAAlmacen(DronAlmacenDTO dronAlmacenDTO) {
        try {
            fm.enviarDronAAlmacen(dronAlmacenDTO);
            return Response.status(200).entity("Dron " + dronAlmacenDTO.getIdDron() + " enviado al almacén correctamente").build();
        } catch (DronNotFoundException e) {
            return Response.status(404).entity("Error: " + e.getMessage()).build();
        } catch (Exception e) {
            return Response.status(500).entity("Error al enviar el dron al almacén: " + e.getMessage()).build();
        }
    }

    @POST
    @Path("/almacen/reparar")
    @ApiOperation(value = "Reparar el dron más cercano a la puerta del almacén",
                  notes = "Realiza tareas de mantenimiento sobre el dron que está más cerca de la puerta (último en entrar). Una vez reparado, se saca del almacén")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Dron reparado y sacado del almacén", response = Dron.class),
            @ApiResponse(code = 404, message = "No hay drones en el almacén"),
            @ApiResponse(code = 500, message = "Error interno del servidor")
    })
    @Produces(MediaType.APPLICATION_JSON)
    public Response repararDron() {
        try {
            Dron dronReparado = fm.repararDron();
            if (dronReparado == null) {
                return Response.status(404).entity("No hay drones en el almacén para reparar").build();
            }
            return Response.status(200).entity(dronReparado).build();
        } catch (Exception e) {
            return Response.status(500).entity("Error al reparar el dron: " + e.getMessage()).build();
        }
    }

    // ENDPOINTS DE PLANES DE VUELO

    @POST
    @Path("/planvuelo/reserva")
    @ApiOperation(value = "Añadir una reserva para un plan de vuelo",
                  notes = "Crea una nueva reserva de plan de vuelo con dron, piloto, fecha, duración y posiciones. Valida conflictos de tiempo y disponibilidad")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Reserva de plan de vuelo creada correctamente", response = ReservaPlanDeVueloDTO.class),
            @ApiResponse(code = 404, message = "Dron o Piloto no encontrado"),
            @ApiResponse(code = 409, message = "Conflicto: El dron está en el almacén o hay solapamiento de horarios"),
            @ApiResponse(code = 500, message = "Error interno del servidor")
    })
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response añadirReservaPlanDeVuelo(ReservaPlanDeVueloDTO reservaPlanDeVueloDTO) {
        try {
            fm.añadirReservaPlanDeVuelo(reservaPlanDeVueloDTO);
            return Response.status(201).entity(reservaPlanDeVueloDTO).build();
        } catch (DronNotFoundException e) {
            return Response.status(404).entity("Error: " + e.getMessage()).build();
        } catch (PilotoNotFoundException e) {
            return Response.status(404).entity("Error: " + e.getMessage()).build();
        } catch (DronEnAlmacenException e) {
            return Response.status(409).entity("Error: El dron está en el almacén y no está disponible. " + e.getMessage()).build();
        } catch (IllegalTImeZoneForThePlanException e) {
            return Response.status(409).entity("Error: Conflicto de horarios. " + e.getMessage()).build();
        } catch (Exception e) {
            return Response.status(500).entity("Error al añadir la reserva: " + e.getMessage()).build();
        }
    }
}
