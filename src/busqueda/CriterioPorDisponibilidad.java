package busqueda;

import catalogo.EntidadCatalogo;

import java.time.LocalDate;

public class CriterioPorDisponibilidad implements CriterioBusqueda{
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private int cantPasajeros;

    public CriterioPorDisponibilidad(LocalDate fechaInicio, LocalDate fechaFin,int cantPasajeros){
        this.fechaInicio=fechaInicio;
        this.fechaFin=fechaFin;
        this.cantPasajeros=cantPasajeros;
    }

    @Override
    public boolean cumple(EntidadCatalogo item) {
        return item.tieneCupo(fechaInicio,fechaFin,cantPasajeros);
    }
}
