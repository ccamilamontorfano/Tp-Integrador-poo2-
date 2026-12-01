package busqueda;

import catalogo.EntidadCatalogo;

public class CriterioNOT implements CriterioBusqueda{
    private CriterioBusqueda criterio;

    public CriterioNOT(CriterioBusqueda criterio){
        this.criterio=criterio;
    }

    @Override
    public boolean cumple(EntidadCatalogo item) {
        return !criterio.cumple(item);
    }
}
