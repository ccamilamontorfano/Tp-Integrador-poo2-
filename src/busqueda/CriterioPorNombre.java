package busqueda;

import catalogo.EntidadCatalogo;

import java.util.Locale;

public class CriterioPorNombre implements CriterioBusqueda{
    private String texto;

    public CriterioPorNombre(String texto){
        this.texto = texto.toLowerCase(Locale.ROOT);
    }

    public boolean cumple(EntidadCatalogo item){
        return item.getNombre().toLowerCase(Locale.ROOT).contains(texto);
    }
}
