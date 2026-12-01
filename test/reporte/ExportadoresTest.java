package reporte;

import busqueda.Catalogo;
import catalogo.Categoria;
import catalogo.ServicioIndividual;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExportadoresTest {
    private FixtureReportes datos;
    private Reporte masReservados;
    private Reporte ocupacion;
    private Reporte exposicion;

    // SETUP
    @BeforeEach
    public void setUp(){
        datos = new FixtureReportes();
        masReservados = new ReporteServicioMasReservado(datos.catalogo, datos.reservas,datos.desde, datos.hasta);
        ocupacion = new ReporteOcupacion(datos.catalogo, datos.desde, datos.hasta);
        exposicion = new ReporteExposicionProveedores(datos.catalogo);
    }

    private String exportar(Reporte reporte, ExportadorReporte exportador){
        reporte.aceptar(exportador);
        return exportador.getResultado();
    }

    @Test
    public void textoPlanoDelReporteDeServiciosMasReservados(){
        assertEquals("""
                Servicios mas reservados (2026-02-01 a 2026-02-28)
                Hotel Central - unidades: 3 - precio base: 15000.00 - precio promedio cobrado: 15000.00
                Pack Escapada - unidades: 2 - precio base: 19000.00 - precio promedio cobrado: 17100.00
                Excursion Guiada Museo - unidades: 0 - precio base: 4000.00 - precio promedio cobrado: 0.00
                Resort Playa - unidades: 0 - precio base: 30000.00 - precio promedio cobrado: 0.00
                """, exportar(masReservados, new ExportadorTextoPlano()));
    }

    @Test
    public void csvDelReporteDeServiciosMasReservados(){
        assertEquals("""
                Servicio,Unidades,Precio base,Precio promedio cobrado
                Hotel Central,3,15000.00,15000.00
                Pack Escapada,2,19000.00,17100.00
                Excursion Guiada Museo,0,4000.00,0.00
                Resort Playa,0,30000.00,0.00
                """, exportar(masReservados, new ExportadorCsv()));
    }

    @Test
    public void htmlDelReporteDeServiciosMasReservados(){
        assertEquals("""
                <html><body>
                <h1>Servicios mas reservados (2026-02-01 a 2026-02-28)</h1>
                <table>
                <tr><th>Servicio</th><th>Unidades</th><th>Precio base</th><th>Precio promedio cobrado</th></tr>
                <tr><td>Hotel Central</td><td>3</td><td>15000.00</td><td>15000.00</td></tr>
                <tr><td>Pack Escapada</td><td>2</td><td>19000.00</td><td>17100.00</td></tr>
                <tr><td>Excursion Guiada Museo</td><td>0</td><td>4000.00</td><td>0.00</td></tr>
                <tr><td>Resort Playa</td><td>0</td><td>30000.00</td><td>0.00</td></tr>
                </table>
                </body></html>
                """, exportar(masReservados, new ExportadorHtml()));
    }

    @Test
    public void textoPlanoDelReporteDeOcupacion(){
        assertEquals("""
                Ocupacion y cupo disponible (2026-02-01 a 2026-02-28)
                Alojamiento - cupos totales: 560 - reservados: 7 - libres: 553
                Excursion - cupos totales: 560 - reservados: 1 - libres: 559
                """, exportar(ocupacion, new ExportadorTextoPlano()));
    }

    @Test
    public void csvDelReporteDeOcupacion(){
        assertEquals("""
                Categoria,Cupos totales,Cupos reservados,Cupos libres
                Alojamiento,560,7,553
                Excursion,560,1,559
                """, exportar(ocupacion, new ExportadorCsv()));
    }

    @Test
    public void htmlDelReporteDeOcupacion(){
        assertEquals("""
                <html><body>
                <h1>Ocupacion y cupo disponible (2026-02-01 a 2026-02-28)</h1>
                <table>
                <tr><th>Categoria</th><th>Cupos totales</th><th>Cupos reservados</th><th>Cupos libres</th></tr>
                <tr><td>Alojamiento</td><td>560</td><td>7</td><td>553</td></tr>
                <tr><td>Excursion</td><td>560</td><td>1</td><td>559</td></tr>
                </table>
                </body></html>
                """, exportar(ocupacion, new ExportadorHtml()));
    }

    @Test
    public void textoPlanoDelReporteDeExposicion(){
        assertEquals("""
                Exposicion por proveedor
                Hoteles SA - servicios: 2 - 66.7% del catalogo
                Museos SRL - servicios: 1 - 33.3% del catalogo
                """, exportar(exposicion, new ExportadorTextoPlano()));
    }

    @Test
    public void csvDelReporteDeExposicion(){
        assertEquals("""
                Proveedor,Servicios,Porcentaje
                Hoteles SA,2,66.7
                Museos SRL,1,33.3
                """, exportar(exposicion, new ExportadorCsv()));
    }

    @Test
    public void htmlDelReporteDeExposicion(){
        assertEquals("""
                <html><body>
                <h1>Exposicion por proveedor</h1>
                <table>
                <tr><th>Proveedor</th><th>Servicios</th><th>Porcentaje</th></tr>
                <tr><td>Hoteles SA</td><td>2</td><td>66.7%</td></tr>
                <tr><td>Museos SRL</td><td>1</td><td>33.3%</td></tr>
                </table>
                </body></html>
                """, exportar(exposicion, new ExportadorHtml()));
    }

    private Reporte reporteConNombreConCaracteresEspeciales(){
        Catalogo catalogo = new Catalogo();
        catalogo.agregarItem(new ServicioIndividual("Hotel \"Sol\", Playa & <Spa>", "Operador", new Categoria("Alojamiento"), 1000f, "hotel", 5));
        return new ReporteServicioMasReservado(catalogo,datos.reservas, datos.desde, datos.hasta);
    }

    @Test
    public void elCsvEscapaLasComasYLasComillas(){
        String csv = exportar(reporteConNombreConCaracteresEspeciales(), new ExportadorCsv());

        assertEquals("""
                Servicio,Unidades,Precio base,Precio promedio cobrado
                "Hotel ""Sol"", Playa & <Spa>",0,1000.00,0.00
                """, csv);
    }

    @Test
    public void elHtmlEscapaLosCaracteresEspeciales(){
        String html = exportar(reporteConNombreConCaracteresEspeciales(), new ExportadorHtml());

        assertEquals(true, html.contains("<td>Hotel \"Sol\", Playa &amp; &lt;Spa&gt;</td>"));
    }

    @Test
    public void unMismoExportadorPuedeVisitarVariosReportes(){
        ExportadorTextoPlano exportador = new ExportadorTextoPlano();

        ocupacion.aceptar(exportador);
        exposicion.aceptar(exportador);

        assertEquals("""
                Exposicion por proveedor
                Hoteles SA - servicios: 2 - 66.7% del catalogo
                Museos SRL - servicios: 1 - 33.3% del catalogo
                """, exportador.getResultado());
    }
}
