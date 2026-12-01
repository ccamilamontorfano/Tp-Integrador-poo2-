package busqueda;

import catalogo.EntidadCatalogo;

import java.util.ArrayList;
import java.util.List;

public class CriterioOR implements CriterioBusqueda{
    private List<CriterioBusqueda> criterios;

    public CriterioOR(CriterioBusqueda...criterios){
        this.criterios = List.of(criterios);
    }

    @Override
    public boolean cumple(EntidadCatalogo item) {
        return criterios.stream().anyMatch(criterio -> criterio.cumple(item));
    }
}
