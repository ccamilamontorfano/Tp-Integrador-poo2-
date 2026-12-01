package busqueda;

import catalogo.EntidadCatalogo;

public interface CriterioBusqueda {
    public boolean cumple(EntidadCatalogo item);
}
