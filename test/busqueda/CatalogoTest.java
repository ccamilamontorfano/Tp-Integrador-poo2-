package busqueda;

import catalogo.Categoria;
import catalogo.EntidadCatalogo;
import catalogo.PaqueteTuristico;
import catalogo.ServicioIndividual;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CatalogoTest {
    private Catalogo catalogo;
    private Categoria alojamiento;
    private Categoria excursion;
    private ServicioIndividual hotel;
    private ServicioIndividual resort;
    private ServicioIndividual museo;
    private PaqueteTuristico paqueteOferta;

    @BeforeEach
    public void setUp(){
        alojamiento = new Categoria("alojamiento");
        excursion = new Categoria("excursion");
        hotel = new ServicioIndividual("Hotel Central ","hoteles sa",alojamiento,15000f,"hotel",5);
        hotel = new ServicioIndividual("Resort Playa ","resort sa",alojamiento,30000f,"resort",3);
        hotel = new ServicioIndividual("Excursion Guiada Museo ","museos sa",excursion,4000f,"hotel",5);
        paqueteOferta = new PaqueteTuristico("paquete oferta", "paquete",10f, List.of(hotel,museo));
        catalogo = new Catalogo();
        catalogo.agregarItem(hotel);
        catalogo.agregarItem(resort);
        catalogo.agregarItem(museo);
        catalogo.agregarItem(paqueteOferta);
    }

    @Test
    public void sePuedenAgregarYQuitarItems(){
        catalogo.quitarItem(resort);
        assertEquals(3,catalogo.getItems().size());
        assertFalse(catalogo.getItems().contains(resort));
    }

    @Test
    public void buscarConUnCriterioSimpleDevuelveLosItemsQueLoCumplen(){
        assertEquals(List.of(hotel,resort,paqueteOferta),catalogo.buscar(new CriterioPorCategoria(alojamiento)));
    }

    @Test
    public void alojamientoANDPrecioMaximoANDDisponible(){
        LocalDate inicio = LocalDate.of(20206,2,8);
        LocalDate fin = LocalDate.of(20206,2,12);
        CriterioBusqueda criterio = new CriterioAND(new CriterioPorCategoria(alojamiento),new CriterioPorPrecioMaximo(20000f),new CriterioPorDisponibilidad(inicio,fin,2));

        assertEquals(List.of(hotel,paqueteOferta),catalogo.buscar(criterio));
    }

    @Test
    public void unItemSinCupoQuedaFueraDeLaBusquedaPorDisponibilidad(){
        LocalDate inicio = LocalDate.of(20206,2,8);
        LocalDate fin = LocalDate.of(20206,2,12);
        hotel.reservarCupo(inicio,fin,5);
        List<EntidadCatalogo> resultado = catalogo.buscar(new CriterioPorDisponibilidad(inicio,fin,1));
        assertEquals(List.of(resort,museo),resultado);
    }

    @Test
    public void nombreContieneHotelOResort(){
        CriterioBusqueda criterio = new CriterioOR(new CriterioPorNombre("hotel"),new CriterioPorNombre("resort"));
        assertEquals(List.of(hotel,resort),catalogo.buscar(criterio));
    }

    @Test
    public void NOTCategoriaExcursion(){
        CriterioBusqueda criterio = new CriterioNOT(new CriterioPorCategoria(excursion));
        assertEquals(List.of(hotel,resort),catalogo.buscar(criterio));
    }

    @Test
    public void nombreContienePaqueteANDNOTCategoriaExcursionANdPrecioMaximo(){
        CriterioBusqueda criterio = new CriterioAND(new CriterioPorNombre("paquete"),new CriterioNOT(new CriterioPorCategoria(excursion)),new CriterioPorPrecioMaximo(25000f));
        assertTrue(catalogo.buscar(criterio).isEmpty());
    }

    @Test
    public void alojamientoANDDisponibleORNombreContieneOferta(){
        LocalDate inicio = LocalDate.of(2026,2,8);
        LocalDate fin = LocalDate.of(2026,2,12);
        resort.reservarCupo(inicio,fin,5);
        CriterioBusqueda criterio = new CriterioOR(new CriterioAND(new CriterioPorCategoria(alojamiento),new CriterioPorDisponibilidad(inicio,fin,1)),new CriterioPorNombre("oferta"));
        assertEquals(List.of(hotel,paqueteOferta),catalogo.buscar(criterio));

    }

    @Test
    public void getServiciosDevuelveLosServiciosIncluyendoLosDeLosPaquetesSinRepetir(){
        assertEquals(List.of(hotel,resort,museo),catalogo.getServicios());
    }


}
