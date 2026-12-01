package reporte;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reporte.VisitorReporte;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class ReporteServiciosMasReservadosTest {
    private FixtureReportes datos;
    private ReporteServicioMasReservado reporte;

    // SETUP
    @BeforeEach
    public void setUp(){
        datos = new FixtureReportes();
        reporte = new ReporteServicioMasReservado(datos.catalogo, datos.reservas,datos.desde, datos.hasta);
    }

    @Test
    public void elReporteSeOrdenaPorUnidadesVendidasDeMayorAMenor(){
        List<FilaServicioResevado> filas = reporte.getFilas();

        assertEquals(4, filas.size());
        assertEquals("Hotel Central", filas.get(0).nombre());
        assertEquals(3, filas.get(0).unidades());
        assertEquals("Pack Escapada", filas.get(1).nombre());
        assertEquals(2, filas.get(1).unidades());
    }

    @Test
    public void losItemsSinVentasQuedanAlFinalOrdenadosPorNombre(){
        List<FilaServicioResevado> filas = reporte.getFilas();

        assertEquals("Excursion Guiada Museo", filas.get(2).nombre());
        assertEquals("Resort Playa", filas.get(3).nombre());
        assertEquals(0, filas.get(3).unidades());
        assertEquals(0f, filas.get(3).precioPromedioCobrado());
    }

    @Test
    public void noCuentanLasReservasCanceladasPendientesNiFueraDelPeriodo(){
        // el hotel tiene reservas por 2 + 1 pasajeros; las otras tres reservas no cuentan
        assertEquals(3, reporte.getFilas().get(0).unidades());
    }

    @Test
    public void elPrecioPromedioCobradoIncluyeElDescuentoDelPaquete(){
        FilaServicioResevado filaPack = reporte.getFilas().get(1);

        assertEquals(19000f, filaPack.precioBase(), 0.01f);
        assertEquals(17100f, filaPack.precioPromedioCobrado(), 0.01f);
    }

    @Test
    public void elReporteTieneTituloYPeriodo(){
        assertEquals("Servicios mas reservados", reporte.getTitulo());
        assertEquals(datos.desde, reporte.getDesde());
        assertEquals(datos.hasta, reporte.getHasta());
    }

    @Test
    public void alAceptarUnVisitorLeIndicaQueVisiteEsteReporte(){
        VisitorReporte visitor = mock(VisitorReporte.class);

        reporte.aceptar(visitor);

        verify(visitor).visitarServicioMasReservado(reporte);
    }
}