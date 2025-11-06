import exceptions.DronNotFoundException;
import exceptions.PilotoNotFoundException;
import exceptions.DronEnAlmacenException;
import exceptions.IllegalTImeZoneForThePlanException;
import manager.DronManager;
import manager.DronManagerImpl;
import models.Dron;
import models.Piloto;
import models.PlanVuelo;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import dto.DronAlmacenDTO;
import dto.ReservaPlanDeVueloDTO;
import dto.PilotoIdDTO;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;

public class DronManagerImplTest {
    private DronManager fm;

    @Before
    public void setUp() {
        fm = DronManagerImpl.getInstance();
    }

    @After
    public void tearDown() {
        fm = null;
    }

    @Test
    public void testAddDronSimple() {
        // Crear un dron de prueba
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");

        // Añadir el dron - si no lanza excepción, el test pasa
        fm.addDron(dron);

        // Verificar que no es null
        Assert.assertNotNull("El dron no debe ser null", dron);
        Assert.assertEquals("El ID debe ser D001", "D001", dron.getId());
    }

    @Test
    public void testAddPilotoSimple() {
        // Crear un piloto de prueba
        Piloto piloto = new Piloto("P001", "Juan", "García López");

        // Añadir el piloto - si no lanza excepción, el test pasa
        fm.addPiloto(piloto);

        // Verificar que no es null
        Assert.assertNotNull("El piloto no debe ser null", piloto);
        Assert.assertEquals("El ID debe ser P001", "P001", piloto.getId());
    }

    @Test
    public void testAddMultipleDronesSimple() {
        // Crear varios drones
        Dron dron1 = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Dron dron2 = new Dron("D002", "Dron Beta", "Parrot", "Anafi");
        Dron dron3 = new Dron("D003", "Dron Gamma", "Autel", "EVO II");

        // Añadir los drones - si no lanzan excepciones, el test pasa
        fm.addDron(dron1);
        fm.addDron(dron2);
        fm.addDron(dron3);

        // Verificar que todos tienen sus IDs correctos
        Assert.assertEquals("D001", dron1.getId());
        Assert.assertEquals("D002", dron2.getId());
        Assert.assertEquals("D003", dron3.getId());
    }

    @Test
    public void testAddMultiplePilotosSimple() {
        // Crear varios pilotos
        Piloto piloto1 = new Piloto("P001", "Juan", "García López");
        Piloto piloto2 = new Piloto("P002", "María", "Rodríguez Pérez");
        Piloto piloto3 = new Piloto("P003", "Carlos", "Martínez Sánchez");

        // Añadir los pilotos - si no lanzan excepciones, el test pasa
        fm.addPiloto(piloto1);
        fm.addPiloto(piloto2);
        fm.addPiloto(piloto3);

        // Verificar que todos tienen sus IDs correctos
        Assert.assertEquals("P001", piloto1.getId());
        Assert.assertEquals("P002", piloto2.getId());
        Assert.assertEquals("P003", piloto3.getId());
    }

    @Test
    public void testDronConHorasVuelo() {
        // Crear un dron con horas de vuelo
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        dron.setHorasVuelo(150.5);

        // Añadir el dron
        fm.addDron(dron);

        // Verificar las horas de vuelo
        Assert.assertEquals("Las horas de vuelo deben ser 150.5", 150.5, dron.getHorasVuelo(), 0.01);
    }

    @Test
    public void testPilotoConHorasVuelo() {
        // Crear un piloto con horas de vuelo
        Piloto piloto = new Piloto("P001", "Juan", "García López");
        piloto.setHorasVuelo(250.75);

        // Añadir el piloto
        fm.addPiloto(piloto);

        // Verificar las horas de vuelo
        Assert.assertEquals("Las horas de vuelo deben ser 250.75", 250.75, piloto.getHorasVuelo(), 0.01);
    }

    @Test
    public void testDronPropiedades() {
        // Crear un dron y verificar todas sus propiedades
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");

        fm.addDron(dron);

        Assert.assertEquals("D001", dron.getId());
        Assert.assertEquals("Dron Alpha", dron.getNombre());
        Assert.assertEquals("DJI", dron.getFabricante());
        Assert.assertEquals("Phantom 4", dron.getModelo());
        Assert.assertEquals(0.0, dron.getHorasVuelo(), 0.01);
    }

    @Test
    public void testPilotoPropiedades() {
        // Crear un piloto y verificar todas sus propiedades
        Piloto piloto = new Piloto("P001", "Juan", "García López");

        fm.addPiloto(piloto);

        Assert.assertEquals("P001", piloto.getId());
        Assert.assertEquals("Juan", piloto.getNombre());
        Assert.assertEquals("García López", piloto.getApellidos());
        Assert.assertEquals(0.0, piloto.getHorasVuelo(), 0.01);
    }

    @Test
    public void testGetListDronesSortedByHorasVuelo() {
        // Crear varios drones con diferentes horas de vuelo
        Dron dron1 = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        dron1.setHorasVuelo(100.0);

        Dron dron2 = new Dron("D002", "Dron Beta", "Parrot", "Anafi");
        dron2.setHorasVuelo(250.0);

        Dron dron3 = new Dron("D003", "Dron Gamma", "Autel", "EVO II");
        dron3.setHorasVuelo(50.0);

        // Añadir los drones
        fm.addDron(dron1);
        fm.addDron(dron2);
        fm.addDron(dron3);

        // Obtener la lista ordenada descendentemente por horas de vuelo
        List<Dron> listaDrones = fm.getListDronesSortedByHorasVuelo();

        // Verificar que la lista no es null y tiene 3 elementos
        Assert.assertNotNull("La lista no debe ser null", listaDrones);
        Assert.assertEquals("Debe haber 3 drones", 3, listaDrones.size());

        // Verificar el orden descendente (mayor a menor)
        Assert.assertEquals("El primer dron debe tener 250 horas", 250.0, listaDrones.get(0).getHorasVuelo(), 0.01);
        Assert.assertEquals("El segundo dron debe tener 100 horas", 100.0, listaDrones.get(1).getHorasVuelo(), 0.01);
        Assert.assertEquals("El tercer dron debe tener 50 horas", 50.0, listaDrones.get(2).getHorasVuelo(), 0.01);
    }

    @Test
    public void testGetListPilotosSortedByHorasVuelo() {
        // Crear varios pilotos con diferentes horas de vuelo
        Piloto piloto1 = new Piloto("P001", "Juan", "García López");
        piloto1.setHorasVuelo(150.0);

        Piloto piloto2 = new Piloto("P002", "María", "Rodríguez Pérez");
        piloto2.setHorasVuelo(300.0);

        Piloto piloto3 = new Piloto("P003", "Carlos", "Martínez Sánchez");
        piloto3.setHorasVuelo(75.0);

        // Añadir los pilotos
        fm.addPiloto(piloto1);
        fm.addPiloto(piloto2);
        fm.addPiloto(piloto3);

        // Obtener la lista ordenada por horas de vuelo
        List<Piloto> listaPilotos = fm.getListPilotosSortedByHorasVuelo();

        // Verificar que la lista no es null y tiene 3 elementos
        Assert.assertNotNull("La lista no debe ser null", listaPilotos);
        Assert.assertEquals("Debe haber 3 pilotos", 3, listaPilotos.size());

        // Verificar el orden ascendente (menor a mayor)
        Assert.assertEquals("El primer piloto debe tener 75 horas", 75.0, listaPilotos.get(0).getHorasVuelo(), 0.01);
        Assert.assertEquals("El segundo piloto debe tener 150 horas", 150.0, listaPilotos.get(1).getHorasVuelo(), 0.01);
        Assert.assertEquals("El tercer piloto debe tener 300 horas", 300.0, listaPilotos.get(2).getHorasVuelo(), 0.01);
    }

    @Test
    public void testGetListDronesSortedVacia() {
        // Obtener la lista sin añadir drones
        List<Dron> listaDrones = fm.getListDronesSortedByHorasVuelo();

        // Verificar que la lista no es null pero está vacía
        Assert.assertNotNull("La lista no debe ser null", listaDrones);
        Assert.assertEquals("La lista debe estar vacía", 0, listaDrones.size());
    }

    @Test
    public void testGetListPilotosSortedVacia() {
        // Obtener la lista sin añadir pilotos
        List<Piloto> listaPilotos = fm.getListPilotosSortedByHorasVuelo();

        // Verificar que la lista no es null pero está vacía
        Assert.assertNotNull("La lista no debe ser null", listaPilotos);
        Assert.assertEquals("La lista debe estar vacía", 0, listaPilotos.size());
    }

    @Test
    public void testEnviarDronAAlmacenSimple() {
        // Crear y añadir un dron
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        fm.addDron(dron);

        // Crear DTO para enviar al almacén
        DronAlmacenDTO dronAlmacenDTO = new DronAlmacenDTO("D001");

        // Enviar el dron al almacén - si no lanza excepción, el test pasa
        fm.enviarDronAAlmacen(dronAlmacenDTO);

        // Verificar que el DTO tiene el ID correcto
        Assert.assertEquals("El ID debe ser D001", "D001", dronAlmacenDTO.getIdDron());
    }

    @Test
    public void testEnviarMultiplesDronesAAlmacen() {
        // Crear y añadir varios drones
        Dron dron1 = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Dron dron2 = new Dron("D002", "Dron Beta", "Parrot", "Anafi");
        Dron dron3 = new Dron("D003", "Dron Gamma", "Autel", "EVO II");

        fm.addDron(dron1);
        fm.addDron(dron2);
        fm.addDron(dron3);

        // Enviar los drones al almacén
        fm.enviarDronAAlmacen(new DronAlmacenDTO("D001"));
        fm.enviarDronAAlmacen(new DronAlmacenDTO("D002"));
        fm.enviarDronAAlmacen(new DronAlmacenDTO("D003"));

        // Si no lanza excepción, el test pasa
        Assert.assertTrue("Test completado sin excepciones", true);
    }

    @Test
    public void testRepararDronSimple() {
        // Crear y añadir un dron
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        fm.addDron(dron);

        // Enviar el dron al almacén
        fm.enviarDronAAlmacen(new DronAlmacenDTO("D001"));

        // Reparar el dron (sacarlo del almacén)
        Dron dronReparado = fm.repararDron();

        // Verificar que el dron reparado no es null y tiene el ID correcto
        Assert.assertNotNull("El dron reparado no debe ser null", dronReparado);
        Assert.assertEquals("El ID debe ser D001", "D001", dronReparado.getId());
    }

    @Test
    public void testRepararDronAlmacenVacio() {
        // Intentar reparar un dron sin que haya ninguno en el almacén
        Dron dronReparado = fm.repararDron();

        // Verificar que retorna null cuando el almacén está vacío
        Assert.assertNull("Debe retornar null cuando no hay drones en el almacén", dronReparado);
    }

    @Test
    public void testEnviarYRepararMultiplesDrones() {
        // Crear y añadir tres drones
        Dron dron1 = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Dron dron2 = new Dron("D002", "Dron Beta", "Parrot", "Anafi");
        Dron dron3 = new Dron("D003", "Dron Gamma", "Autel", "EVO II");

        fm.addDron(dron1);
        fm.addDron(dron2);
        fm.addDron(dron3);

        // Enviar los tres drones al almacén
        fm.enviarDronAAlmacen(new DronAlmacenDTO("D001"));
        fm.enviarDronAAlmacen(new DronAlmacenDTO("D002"));
        fm.enviarDronAAlmacen(new DronAlmacenDTO("D003"));

        // Reparar drones uno por uno (LIFO - Last In First Out)
        Dron reparado1 = fm.repararDron();
        Assert.assertNotNull("El primer dron reparado no debe ser null", reparado1);
        Assert.assertEquals("Debe ser D003 (último en entrar)", "D003", reparado1.getId());

        Dron reparado2 = fm.repararDron();
        Assert.assertNotNull("El segundo dron reparado no debe ser null", reparado2);
        Assert.assertEquals("Debe ser D002", "D002", reparado2.getId());

        Dron reparado3 = fm.repararDron();
        Assert.assertNotNull("El tercer dron reparado no debe ser null", reparado3);
        Assert.assertEquals("Debe ser D001 (primero en entrar)", "D001", reparado3.getId());

        // Verificar que el almacén está vacío
        Dron reparado4 = fm.repararDron();
        Assert.assertNull("No debe haber más drones en el almacén", reparado4);
    }

    @Test
    public void testEnviarYRepararDronConPropiedades() {
        // Crear un dron con todas sus propiedades
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        dron.setHorasVuelo(150.5);

        fm.addDron(dron);

        // Enviar al almacén
        fm.enviarDronAAlmacen(new DronAlmacenDTO("D001"));

        // Reparar el dron
        Dron dronReparado = fm.repararDron();

        // Verificar que todas las propiedades se mantienen
        Assert.assertNotNull("El dron reparado no debe ser null", dronReparado);
        Assert.assertEquals("D001", dronReparado.getId());
        Assert.assertEquals("Dron Alpha", dronReparado.getNombre());
        Assert.assertEquals("DJI", dronReparado.getFabricante());
        Assert.assertEquals("Phantom 4", dronReparado.getModelo());
        Assert.assertEquals(150.5, dronReparado.getHorasVuelo(), 0.01);
    }

    @Test
    public void testAñadirReservaPlanDeVueloSimple() {
        // Crear y añadir un dron y un piloto
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Piloto piloto = new Piloto("P001", "Juan", "García López");

        fm.addDron(dron);
        fm.addPiloto(piloto);

        // Crear una reserva de plan de vuelo
        LocalDateTime fechaInicio = LocalDateTime.of(2025, 11, 10, 10, 0);
        ReservaPlanDeVueloDTO reserva = new ReservaPlanDeVueloDTO(
                "D001",
                "P001",
                fechaInicio,
                2.5,
                "41.3851,2.1734",
                "40.4168,-3.7038"
        );

        // Añadir la reserva - si no lanza excepción, el test pasa
        fm.añadirReservaPlanDeVuelo(reserva);

        // Verificar que las horas de vuelo se actualizaron
        Assert.assertEquals("El dron debe tener 2.5 horas de vuelo", 2.5, dron.getHorasVuelo(), 0.01);
        Assert.assertEquals("El piloto debe tener 2.5 horas de vuelo", 2.5, piloto.getHorasVuelo(), 0.01);
    }

    @Test
    public void testAñadirMultiplesReservasPlanDeVuelo() {
        // Crear y añadir drones y pilotos
        Dron dron1 = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Dron dron2 = new Dron("D002", "Dron Beta", "Parrot", "Anafi");
        Piloto piloto1 = new Piloto("P001", "Juan", "García López");
        Piloto piloto2 = new Piloto("P002", "María", "Rodríguez Pérez");

        fm.addDron(dron1);
        fm.addDron(dron2);
        fm.addPiloto(piloto1);
        fm.addPiloto(piloto2);

        // Crear varias reservas sin solapamiento
        LocalDateTime fecha1 = LocalDateTime.of(2025, 11, 10, 10, 0);
        LocalDateTime fecha2 = LocalDateTime.of(2025, 11, 10, 14, 0);
        LocalDateTime fecha3 = LocalDateTime.of(2025, 11, 11, 10, 0);

        ReservaPlanDeVueloDTO reserva1 = new ReservaPlanDeVueloDTO(
                "D001", "P001", fecha1, 2.0, "41.3851,2.1734", "40.4168,-3.7038"
        );
        ReservaPlanDeVueloDTO reserva2 = new ReservaPlanDeVueloDTO(
                "D002", "P002", fecha2, 3.0, "40.4168,-3.7038", "39.4699,-0.3763"
        );
        ReservaPlanDeVueloDTO reserva3 = new ReservaPlanDeVueloDTO(
                "D001", "P001", fecha3, 1.5, "41.3851,2.1734", "37.3891,-5.9845"
        );

        // Añadir las reservas
        fm.añadirReservaPlanDeVuelo(reserva1);
        fm.añadirReservaPlanDeVuelo(reserva2);
        fm.añadirReservaPlanDeVuelo(reserva3);

        // Verificar las horas acumuladas
        Assert.assertEquals("D001 debe tener 3.5 horas", 3.5, dron1.getHorasVuelo(), 0.01);
        Assert.assertEquals("D002 debe tener 3.0 horas", 3.0, dron2.getHorasVuelo(), 0.01);
        Assert.assertEquals("P001 debe tener 3.5 horas", 3.5, piloto1.getHorasVuelo(), 0.01);
        Assert.assertEquals("P002 debe tener 3.0 horas", 3.0, piloto2.getHorasVuelo(), 0.01);
    }

    @Test
    public void testGetPlanesDeVueloToAPilotSimple() {
        // Crear y añadir un dron y un piloto
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Piloto piloto = new Piloto("P001", "Juan", "García López");

        fm.addDron(dron);
        fm.addPiloto(piloto);

        // Crear una reserva
        LocalDateTime fechaInicio = LocalDateTime.of(2025, 11, 10, 10, 0);
        ReservaPlanDeVueloDTO reserva = new ReservaPlanDeVueloDTO(
                "D001", "P001", fechaInicio, 2.5, "41.3851,2.1734", "40.4168,-3.7038"
        );
        fm.añadirReservaPlanDeVuelo(reserva);

        // Obtener los planes de vuelo del piloto
        PilotoIdDTO pilotoDTO = new PilotoIdDTO("P001");
        List<PlanVuelo> planesDelPiloto = fm.getPlanesDeVueloToAPilot(pilotoDTO);

        // Verificar que hay 1 plan de vuelo
        Assert.assertNotNull("La lista no debe ser null", planesDelPiloto);
        Assert.assertEquals("Debe haber 1 plan de vuelo", 1, planesDelPiloto.size());
        Assert.assertEquals("El plan debe ser del piloto P001", "P001", planesDelPiloto.get(0).getIdPiloto());
    }

    @Test
    public void testGetPlanesDeVueloToAPilotMultiples() {
        // Crear y añadir drones y pilotos
        Dron dron1 = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Dron dron2 = new Dron("D002", "Dron Beta", "Parrot", "Anafi");
        Piloto piloto1 = new Piloto("P001", "Juan", "García López");
        Piloto piloto2 = new Piloto("P002", "María", "Rodríguez Pérez");

        fm.addDron(dron1);
        fm.addDron(dron2);
        fm.addPiloto(piloto1);
        fm.addPiloto(piloto2);

        // Crear varias reservas para P001
        LocalDateTime fecha1 = LocalDateTime.of(2025, 11, 10, 10, 0);
        LocalDateTime fecha2 = LocalDateTime.of(2025, 11, 11, 10, 0);
        LocalDateTime fecha3 = LocalDateTime.of(2025, 11, 12, 10, 0);

        fm.añadirReservaPlanDeVuelo(new ReservaPlanDeVueloDTO(
                "D001", "P001", fecha1, 2.0, "41.3851,2.1734", "40.4168,-3.7038"
        ));
        fm.añadirReservaPlanDeVuelo(new ReservaPlanDeVueloDTO(
                "D002", "P001", fecha2, 3.0, "40.4168,-3.7038", "39.4699,-0.3763"
        ));
        fm.añadirReservaPlanDeVuelo(new ReservaPlanDeVueloDTO(
                "D001", "P002", fecha3, 1.5, "41.3851,2.1734", "37.3891,-5.9845"
        ));

        // Obtener los planes de P001
        List<PlanVuelo> planesPiloto1 = fm.getPlanesDeVueloToAPilot(new PilotoIdDTO("P001"));

        // Verificar que P001 tiene 2 planes
        Assert.assertNotNull("La lista no debe ser null", planesPiloto1);
        Assert.assertEquals("P001 debe tener 2 planes de vuelo", 2, planesPiloto1.size());
    }

    @Test
    public void testGetPlanesDeVueloToAPilotVacio() {
        // Crear y añadir un piloto sin planes de vuelo
        Piloto piloto = new Piloto("P001", "Juan", "García López");
        fm.addPiloto(piloto);

        // Obtener los planes del piloto (debe estar vacío)
        List<PlanVuelo> planes = fm.getPlanesDeVueloToAPilot(new PilotoIdDTO("P001"));

        // Verificar que la lista está vacía
        Assert.assertNotNull("La lista no debe ser null", planes);
        Assert.assertEquals("La lista debe estar vacía", 0, planes.size());
    }

    @Test
    public void testGetPlanesDeVueloToADronSimple() {
        // Crear y añadir un dron y un piloto
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Piloto piloto = new Piloto("P001", "Juan", "García López");

        fm.addDron(dron);
        fm.addPiloto(piloto);

        // Crear una reserva
        LocalDateTime fechaInicio = LocalDateTime.of(2025, 11, 10, 10, 0);
        ReservaPlanDeVueloDTO reserva = new ReservaPlanDeVueloDTO(
                "D001", "P001", fechaInicio, 2.5, "41.3851,2.1734", "40.4168,-3.7038"
        );
        fm.añadirReservaPlanDeVuelo(reserva);

        // Obtener los planes de vuelo del dron
        List<PlanVuelo> planesDelDron = fm.getPlanesDeVueloToADron("D001");

        // Verificar que hay 1 plan de vuelo
        Assert.assertNotNull("La lista no debe ser null", planesDelDron);
        Assert.assertEquals("Debe haber 1 plan de vuelo", 1, planesDelDron.size());
    }

    @Test
    public void testGetPlanesDeVueloToADronMultiples() {
        // Crear y añadir drones y pilotos
        Dron dron1 = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Dron dron2 = new Dron("D002", "Dron Beta", "Parrot", "Anafi");
        Piloto piloto1 = new Piloto("P001", "Juan", "García López");
        Piloto piloto2 = new Piloto("P002", "María", "Rodríguez Pérez");

        fm.addDron(dron1);
        fm.addDron(dron2);
        fm.addPiloto(piloto1);
        fm.addPiloto(piloto2);

        // Crear varias reservas para D001
        LocalDateTime fecha1 = LocalDateTime.of(2025, 11, 10, 10, 0);
        LocalDateTime fecha2 = LocalDateTime.of(2025, 11, 11, 10, 0);
        LocalDateTime fecha3 = LocalDateTime.of(2025, 11, 12, 10, 0);

        fm.añadirReservaPlanDeVuelo(new ReservaPlanDeVueloDTO(
                "D001", "P001", fecha1, 2.0, "41.3851,2.1734", "40.4168,-3.7038"
        ));
        fm.añadirReservaPlanDeVuelo(new ReservaPlanDeVueloDTO(
                "D001", "P002", fecha2, 3.0, "40.4168,-3.7038", "39.4699,-0.3763"
        ));
        fm.añadirReservaPlanDeVuelo(new ReservaPlanDeVueloDTO(
                "D002", "P001", fecha3, 1.5, "41.3851,2.1734", "37.3891,-5.9845"
        ));

        // Obtener los planes de D001
        List<PlanVuelo> planesDron1 = fm.getPlanesDeVueloToADron("D001");

        // Verificar que D001 tiene 2 planes
        Assert.assertNotNull("La lista no debe ser null", planesDron1);
        Assert.assertEquals("D001 debe tener 2 planes de vuelo", 2, planesDron1.size());
    }

    @Test
    public void testGetPlanesDeVueloToADronVacio() {
        // Crear y añadir un dron sin planes de vuelo
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        fm.addDron(dron);

        // Obtener los planes del dron (debe estar vacío)
        List<PlanVuelo> planes = fm.getPlanesDeVueloToADron("D001");

        // Verificar que la lista está vacía
        Assert.assertNotNull("La lista no debe ser null", planes);
        Assert.assertEquals("La lista debe estar vacía", 0, planes.size());
    }

    @Test
    public void testReservaActualizaHorasCorrectamente() {
        // Crear dron y piloto con horas iniciales
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        dron.setHorasVuelo(100.0);
        Piloto piloto = new Piloto("P001", "Juan", "García López");
        piloto.setHorasVuelo(200.0);

        fm.addDron(dron);
        fm.addPiloto(piloto);

        // Añadir una reserva de 5.5 horas
        LocalDateTime fechaInicio = LocalDateTime.of(2025, 11, 10, 10, 0);
        fm.añadirReservaPlanDeVuelo(new ReservaPlanDeVueloDTO(
                "D001", "P001", fechaInicio, 5.5, "41.3851,2.1734", "40.4168,-3.7038"
        ));

        // Verificar que las horas se acumularon correctamente
        Assert.assertEquals("El dron debe tener 105.5 horas", 105.5, dron.getHorasVuelo(), 0.01);
        Assert.assertEquals("El piloto debe tener 205.5 horas", 205.5, piloto.getHorasVuelo(), 0.01);
    }

    // ========== TESTS DE EXCEPCIONES ==========

    @Test(expected = DronNotFoundException.class)
    public void testDronNotFoundExceptionAlBuscarDronInexistente() {
        // Intentar crear una reserva con un dron que no existe
        Piloto piloto = new Piloto("P001", "Juan", "García López");
        fm.addPiloto(piloto);

        LocalDateTime fechaInicio = LocalDateTime.of(2025, 11, 10, 10, 0);
        ReservaPlanDeVueloDTO reserva = new ReservaPlanDeVueloDTO(
                "D999", "P001", fechaInicio, 2.5, "41.3851,2.1734", "40.4168,-3.7038"
        );

        // Esto debe lanzar DronNotFoundException
        fm.añadirReservaPlanDeVuelo(reserva);
    }

    @Test(expected = PilotoNotFoundException.class)
    public void testPilotoNotFoundExceptionAlBuscarPilotoInexistente() {
        // Intentar crear una reserva con un piloto que no existe
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        fm.addDron(dron);

        LocalDateTime fechaInicio = LocalDateTime.of(2025, 11, 10, 10, 0);
        ReservaPlanDeVueloDTO reserva = new ReservaPlanDeVueloDTO(
                "D001", "P999", fechaInicio, 2.5, "41.3851,2.1734", "40.4168,-3.7038"
        );

        // Esto debe lanzar PilotoNotFoundException
        fm.añadirReservaPlanDeVuelo(reserva);
    }

    @Test(expected = DronEnAlmacenException.class)
    public void testDronEnAlmacenExceptionAlIntentarUsarDronEnAlmacen() {
        // Crear dron y piloto
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Piloto piloto = new Piloto("P001", "Juan", "García López");

        fm.addDron(dron);
        fm.addPiloto(piloto);

        // Enviar el dron al almacén
        fm.enviarDronAAlmacen(new DronAlmacenDTO("D001"));

        // Intentar crear una reserva con el dron que está en el almacén
        LocalDateTime fechaInicio = LocalDateTime.of(2025, 11, 10, 10, 0);
        ReservaPlanDeVueloDTO reserva = new ReservaPlanDeVueloDTO(
                "D001", "P001", fechaInicio, 2.5, "41.3851,2.1734", "40.4168,-3.7038"
        );

        // Esto debe lanzar DronEnAlmacenException
        fm.añadirReservaPlanDeVuelo(reserva);
    }

    @Test(expected = IllegalTImeZoneForThePlanException.class)
    public void testIllegalTimeZoneExceptionAlSolaparReservas() {
        // Crear dron y piloto
        Dron dron = new Dron("D001", "Dron Alpha", "DJI", "Phantom 4");
        Piloto piloto = new Piloto("P001", "Juan", "García López");

        fm.addDron(dron);
        fm.addPiloto(piloto);

        // Crear primera reserva: 10:00 - 12:00 (2 horas)
        LocalDateTime fecha1 = LocalDateTime.of(2025, 11, 10, 10, 0);
        ReservaPlanDeVueloDTO reserva1 = new ReservaPlanDeVueloDTO(
                "D001", "P001", fecha1, 2.0, "41.3851,2.1734", "40.4168,-3.7038"
        );
        fm.añadirReservaPlanDeVuelo(reserva1);

        // Intentar crear segunda reserva que solapa: 11:00 - 13:00 (2 horas)
        LocalDateTime fecha2 = LocalDateTime.of(2025, 11, 10, 11, 0);
        ReservaPlanDeVueloDTO reserva2 = new ReservaPlanDeVueloDTO(
                "D001", "P001", fecha2, 2.0, "40.4168,-3.7038", "39.4699,-0.3763"
        );

        // Esto debe lanzar IllegalTImeZoneForThePlanException
        fm.añadirReservaPlanDeVuelo(reserva2);
    }
}
