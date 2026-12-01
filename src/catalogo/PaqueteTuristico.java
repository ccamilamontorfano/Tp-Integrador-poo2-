package catalogo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PaqueteTuristico implements EntidadCatalogo {
    private String nombre;
    private String descripcion;
    private float descuento;
    private List<EntidadCatalogo> items = new ArrayList<>();

    public PaqueteTuristico(String nombre,String descripcion,float descuento,List<EntidadCatalogo> items){
        this.nombre=nombre;
        this.descripcion=descripcion;
        this.descuento =descuento;
        this.items=items;
    }

    public String getNombre(){
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public float getPrecioBase() {
        float precioBase =0;
        for(EntidadCatalogo item : items){
            precioBase+=item.getPrecioFinal();
        }
        return  precioBase;
    }

    public float getDescuento(){
        return descuento;
    }

    public float getPrecioFinal(){
        float descuento = (this.getPrecioBase()*(this.getDescuento()/100));
        return this.getPrecioBase()- descuento;
    }

    public List<EntidadCatalogo> getItems(){
        return items;
    }

    public void agregarItem(EntidadCatalogo item){
        items.add(item);
    }

    public void eliminarItem(EntidadCatalogo item){
        items.remove(item);
    }

    public void reservarCupo(LocalDate fechaInicio, LocalDate fechaFin, int cantPasajeros){
        this.getItems().forEach(item -> item.reservarCupo(fechaInicio, fechaFin, cantPasajeros));
    }

    public void devolverCupo(LocalDate fechaInicio, LocalDate fechaFin, int cantPasajeros) {
        this.getItems().forEach(item -> item.devolverCupo(fechaInicio, fechaFin, cantPasajeros));
    }

    public boolean tieneCupo(LocalDate fechaInicio, LocalDate fechaFin, int cantPasajeros){
        return this.getItems().stream().allMatch(item -> item.tieneCupo(fechaInicio, fechaFin, cantPasajeros));
    }

    @Override
    public boolean tieneCategoria(Categoria categoria) {
        return items.stream().anyMatch(item -> item.tieneCategoria(categoria));
    }

    public List<ServicioIndividual> getServicios(){
        return items.stream().flatMap(item -> item.getServicios().stream()).toList();
    }
}
