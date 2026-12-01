package busqueda;

import catalogo.EntidadCatalogo;
import catalogo.ServicioIndividual;

import java.io.Serial;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Catalogo {
    private List<EntidadCatalogo> items;

    public Catalogo(){
        this.items= new ArrayList<>();
    }

    public void agregarItem(EntidadCatalogo nuevoItem){
        items.add(nuevoItem);
    }

    public void quitarItem(EntidadCatalogo item){
        items.remove(item);
    }

    public List<EntidadCatalogo> getItems(){
        return items;
    }

    public List<EntidadCatalogo> buscar(CriterioBusqueda criterio){
        return items.stream().filter(criterio :: cumple).toList();
    }

    public List<ServicioIndividual> getServicios(){
        Set<ServicioIndividual> servicios = new LinkedHashSet<>();
        for(EntidadCatalogo item : items){
            servicios.addAll(item.getServicios());
        }
        return new ArrayList<>(servicios);
    }
}
