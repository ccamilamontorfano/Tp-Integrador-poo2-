package busqueda;

import catalogo.EntidadCatalogo;

import java.util.ArrayList;
import java.util.List;

public class CriterioAND implements CriterioBusqueda{
    private List<CriterioBusqueda> criterios;

    public CriterioAND(CriterioBusqueda...criterios){
        this.criterios=List.of(criterios);
    }

    public boolean cumple(EntidadCatalogo item) {
        return criterios.stream().allMatch(criterio -> criterio.cumple(item));
    }
}
