package busqueda;

import catalogo.EntidadCatalogo;

public class CriterioPorPrecioMaximo implements CriterioBusqueda{
    private float precioMaximo;

    public CriterioPorPrecioMaximo(float precioMaximo){
        this.precioMaximo= precioMaximo;
    }

    @Override
    public boolean cumple(EntidadCatalogo item) {
        return item.getPrecioBase() <= precioMaximo;
    }
}
