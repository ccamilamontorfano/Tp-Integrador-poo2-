package reporte;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class ReporteOcupacionTest {
    private FixtureReportes datos;
    private ReporteOcupacion reporte;

    // SETUP
    @BeforeEach
    public void setUp(){
        datos = new FixtureReportes();
        reporte = new ReporteOcupacion(datos.catalogo, datos.desde, datos.hasta);
    }

    @Test
    public void hayUnaFilaPorCategoriaConSusCupos(){
        List<FilaOcupacion> filas = reporte.getFilas();

        assertEquals(2, filas.size());
        // alojamiento: (10 + 10) cupos x 28 dias; reservados: 2 dias x 2 pasajeros + 3 pasajeros
        assertEquals(new FilaOcupacion("Alojamiento", 560, 7, 553), filas.get(0));
        assertEquals(new FilaOcupacion("Excursion", 560, 1, 559), filas.get(1));
    }

    @Test
    public void losServiciosDentroDeUnPaqueteNoSeCuentanDosVeces(){
        // el hotel y el museo estan en el catalogo y tambien dentro del pack
        long totalAlojamiento = reporte.getFilas().get(0).cuposTotales();

        assertEquals(560, totalAlojamiento);
    }

    @Test
    public void lasReservasFueraDelPeriodoNoSeCuentan(){
        // el hotel tiene 5 cupos reservados en marzo, que no estan en el reporte de febrero
        assertEquals(7, reporte.getFilas().get(0).cuposReservados());
    }

    @Test
    public void elReporteTieneTituloYPeriodo(){
        assertEquals("Ocupacion y cupo disponible", reporte.getTitulo());
        assertEquals(datos.desde, reporte.getDesde());
        assertEquals(datos.hasta, reporte.getHasta());
    }

    @Test
    public void alAceptarUnVisitorLeIndicaQueVisiteEsteReporte(){
        VisitorReporte visitor = mock(VisitorReporte.class);

        reporte.aceptar(visitor);

        verify(visitor).visitarOcupacion(reporte);
    }
}
