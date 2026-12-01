package reporte;


import busqueda.Catalogo;
import catalogo.Categoria;
import catalogo.ServicioIndividual;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReporteOcupacion implements Reporte {
    private Catalogo catalogo;
    private LocalDate desde;
    private LocalDate hasta;

    public ReporteOcupacion(Catalogo catalogo, LocalDate desde, LocalDate hasta){
        this.catalogo = catalogo;
        this.desde = desde;
        this.hasta = hasta;
    }

    public String getTitulo(){
        return "Ocupacion y cupo disponible";
    }

    public LocalDate getDesde(){
        return desde;
    }

    public LocalDate getHasta(){
        return hasta;
    }

    public void aceptar(VisitorReporte visitor){
        visitor.visitarOcupacion(this);
    }
    
    public List<FilaOcupacion> getFilas(){
        Map<Categoria, long[]> acumulado = new LinkedHashMap<>();
        for(ServicioIndividual servicio : catalogo.getServicios()){
            long[] cupos = acumulado.computeIfAbsent(servicio.getCategoria(), categoria -> new long[2]);
            for(LocalDate dia = desde; !dia.isAfter(hasta); dia = dia.plusDays(1)){
                cupos[0] += servicio.getCapacidad();
                cupos[1] += servicio.getCapacidad() - servicio.capacidadSobrante(dia);
            }
        }
        List<FilaOcupacion> filas = new ArrayList<>();
        for(Map.Entry<Categoria, long[]> entrada : acumulado.entrySet()){
            long totales = entrada.getValue()[0];
            long reservados = entrada.getValue()[1];
            filas.add(new FilaOcupacion(entrada.getKey().getNombre(), totales, reservados, totales - reservados));
        }
        return filas;
    }
}