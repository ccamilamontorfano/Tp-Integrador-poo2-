package reporte;


import busqueda.Catalogo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class ReporteExposicionProveedoresTest {
    private FixtureReportes datos;
    private ReporteExposicionProveedores reporte;

    // SETUP
    @BeforeEach
    public void setUp(){
        datos = new FixtureReportes();
        reporte = new ReporteExposicionProveedores(datos.catalogo);
    }

    @Test
    public void elPorcentajeSeCalculaSobreLosServiciosDelCatalogoOrdenadoDeMayorAMenor(){
        List<FilaExposicion> filas = reporte.getFilas();

        assertEquals(2, filas.size());
        assertEquals("Hoteles SA", filas.get(0).proveedor());
        assertEquals(2, filas.get(0).cantidadServicios());
        assertEquals(66.67, filas.get(0).porcentaje(), 0.01);
        assertEquals("Museos SRL", filas.get(1).proveedor());
        assertEquals(33.33, filas.get(1).porcentaje(), 0.01);
    }

    @Test
    public void unCatalogoVacioNoTieneFilas(){
        ReporteExposicionProveedores reporteVacio = new ReporteExposicionProveedores(new Catalogo());

        assertTrue(reporteVacio.getFilas().isEmpty());
    }

    @Test
    public void elReporteTieneTitulo(){
        assertEquals("Exposicion por proveedor", reporte.getTitulo());
    }

    @Test
    public void alAceptarUnVisitorLeIndicaQueVisiteEsteReporte(){
        VisitorReporte visitor = mock(VisitorReporte.class);

        reporte.aceptar(visitor);

        verify(visitor).visitarExposicionProveedores(reporte);
    }
}
