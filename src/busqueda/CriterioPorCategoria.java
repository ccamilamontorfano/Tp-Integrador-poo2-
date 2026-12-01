package busqueda;

import catalogo.Categoria;
import catalogo.EntidadCatalogo;

public class CriterioPorCategoria implements CriterioBusqueda{
    private Categoria categoria;

    public CriterioPorCategoria(Categoria categoria){
        this.categoria = categoria;
    }

    public boolean cumple(EntidadCatalogo item) {
        return item.tieneCategoria(categoria);
    }
}
