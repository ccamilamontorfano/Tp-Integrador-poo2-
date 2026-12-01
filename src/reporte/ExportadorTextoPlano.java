package reporte;

import java.util.Locale;

public class ExportadorTextoPlano implements ExportadorReporte {
    private String resultado = "";

    public String getResultado(){
        return resultado;
    }

    public void visitarServicioMasReservado(ReporteServicioMasReservado reporte){
        StringBuilder texto = new StringBuilder(reporte.getTitulo() + " (" + reporte.getDesde() + " a " + reporte.getHasta() + ")\n");
        for(FilaServicioResevado fila : reporte.getFilas()){
            texto.append(String.format(Locale.US, "%s - unidades: %d - precio base: %.2f - precio promedio cobrado: %.2f\n",
                    fila.nombre(), fila.unidades(), fila.precioBase(), fila.precioPromedioCobrado()));
        }
        resultado = texto.toString();
    }

    public void visitarOcupacion(ReporteOcupacion reporte){
        StringBuilder texto = new StringBuilder(reporte.getTitulo() + " (" + reporte.getDesde() + " a " + reporte.getHasta() + ")\n");
        for(FilaOcupacion fila : reporte.getFilas()){
            texto.append(String.format(Locale.US, "%s - cupos totales: %d - reservados: %d - libres: %d\n",
                    fila.categoria(), fila.cuposTotales(), fila.cuposReservados(), fila.cuposLibres()));
        }
        resultado = texto.toString();
    }

    @Override
    public void visitarExposicionProveedores(ReporteExposicionProveedores reporte){
        StringBuilder texto = new StringBuilder(reporte.getTitulo() + "\n");
        for(FilaExposicion fila : reporte.getFilas()){
            texto.append(String.format(Locale.US, "%s - servicios: %d - %.1f%% del catalogo\n",
                    fila.proveedor(), fila.cantidadServicios(), fila.porcentaje()));
        }
        resultado = texto.toString();
    }
}
