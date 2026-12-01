package reporte;

import java.util.Locale;

public class ExportadorHtml implements ExportadorReporte {
    private String resultado = "";

    @Override
    public String getResultado(){
        return resultado;
    }

    @Override
    public void visitarServicioMasReservado(ReporteServicioMasReservado reporte){
        StringBuilder html = comienzo(reporte.getTitulo() + " (" + reporte.getDesde() + " a " + reporte.getHasta() + ")",
                "Servicio", "Unidades", "Precio base", "Precio promedio cobrado");
        for(FilaServicioResevado fila : reporte.getFilas()){
            html.append(String.format(Locale.US, "<tr><td>%s</td><td>%d</td><td>%.2f</td><td>%.2f</td></tr>\n",
                    escapar(fila.nombre()), fila.unidades(), fila.precioBase(), fila.precioPromedioCobrado()));
        }
        resultado = fin(html);
    }

    @Override
    public void visitarOcupacion(ReporteOcupacion reporte){
        StringBuilder html = comienzo(reporte.getTitulo() + " (" + reporte.getDesde() + " a " + reporte.getHasta() + ")",
                "Categoria", "Cupos totales", "Cupos reservados", "Cupos libres");
        for(FilaOcupacion fila : reporte.getFilas()){
            html.append(String.format(Locale.US, "<tr><td>%s</td><td>%d</td><td>%d</td><td>%d</td></tr>\n",
                    escapar(fila.categoria()), fila.cuposTotales(), fila.cuposReservados(), fila.cuposLibres()));
        }
        resultado = fin(html);
    }

    @Override
    public void visitarExposicionProveedores(ReporteExposicionProveedores reporte){
        StringBuilder html = comienzo(reporte.getTitulo(), "Proveedor", "Servicios", "Porcentaje");
        for(FilaExposicion fila : reporte.getFilas()){
            html.append(String.format(Locale.US, "<tr><td>%s</td><td>%d</td><td>%.1f%%</td></tr>\n",
                    escapar(fila.proveedor()), fila.cantidadServicios(), fila.porcentaje()));
        }
        resultado = fin(html);
    }

    private StringBuilder comienzo(String titulo, String... columnas){
        StringBuilder html = new StringBuilder("<html><body>\n<h1>" + escapar(titulo) + "</h1>\n<table>\n<tr>");
        for(String columna : columnas){
            html.append("<th>").append(columna).append("</th>");
        }
        return html.append("</tr>\n");
    }

    private String fin(StringBuilder html){
        return html.append("</table>\n</body></html>\n").toString();
    }

    private String escapar(String valor){
        return valor.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
