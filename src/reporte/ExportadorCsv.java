package reporte;

import java.util.Locale;

public class ExportadorCsv implements ExportadorReporte {
    private String resultado = "";

    public String getResultado(){
        return resultado;
    }

    public void visitarServicioMasReservado(ReporteServicioMasReservado reporte){
        StringBuilder csv = new StringBuilder("Servicio,Unidades,Precio base,Precio promedio cobrado\n");
        for(FilaServicioResevado fila : reporte.getFilas()){
            csv.append(String.format(Locale.US, "%s,%d,%.2f,%.2f\n",
                    escapar(fila.nombre()), fila.unidades(), fila.precioBase(), fila.precioPromedioCobrado()));
        }
        resultado = csv.toString();
    }

    public void visitarOcupacion(ReporteOcupacion reporte){
        StringBuilder csv = new StringBuilder("Categoria,Cupos totales,Cupos reservados,Cupos libres\n");
        for(FilaOcupacion fila : reporte.getFilas()){
            csv.append(String.format(Locale.US, "%s,%d,%d,%d\n",
                    escapar(fila.categoria()), fila.cuposTotales(), fila.cuposReservados(), fila.cuposLibres()));
        }
        resultado = csv.toString();
    }

    @Override
    public void visitarExposicionProveedores(ReporteExposicionProveedores reporte){
        StringBuilder csv = new StringBuilder("Proveedor,Servicios,Porcentaje\n");
        for(FilaExposicion fila : reporte.getFilas()){
            csv.append(String.format(Locale.US, "%s,%d,%.1f\n",
                    escapar(fila.proveedor()), fila.cantidadServicios(), fila.porcentaje()));
        }
        resultado = csv.toString();
    }

    private String escapar(String valor){
        if(valor.contains(",") || valor.contains("\"") || valor.contains("\n")){
            return "\"" + valor.replace("\"", "\"\"") + "\"";
        }
        return valor;
    }
}