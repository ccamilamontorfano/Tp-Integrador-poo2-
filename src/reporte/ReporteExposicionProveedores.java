package reporte;


import busqueda.Catalogo;
import catalogo.ServicioIndividual;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReporteExposicionProveedores implements Reporte {
    private Catalogo catalogo;

    public ReporteExposicionProveedores(Catalogo catalogo){
        this.catalogo = catalogo;
    }

    public String getTitulo(){
        return "Exposicion por proveedor";
    }

    public void aceptar(VisitorReporte visitor){
        visitor.visitarExposicionProveedores(this);
    }

    public List<FilaExposicion> getFilas(){
        List<ServicioIndividual> servicios = catalogo.getServicios();
        Map<String, Integer> cantidadPorProveedor = new LinkedHashMap<>();
        for(ServicioIndividual servicio : servicios){
            cantidadPorProveedor.merge(servicio.getProveedor(), 1, Integer::sum);
        }
        List<FilaExposicion> filas = new ArrayList<>();
        for(Map.Entry<String, Integer> entrada : cantidadPorProveedor.entrySet()){
            double porcentaje = 100.0 * entrada.getValue() / servicios.size();
            filas.add(new FilaExposicion(entrada.getKey(), entrada.getValue(), porcentaje));
        }
        filas.sort(Comparator.comparingInt(FilaExposicion::cantidadServicios).reversed()
                .thenComparing(FilaExposicion::proveedor));
        return filas;
    }
}
