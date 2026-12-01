package catalogo;

import java.util.Objects;

public class Categoria {
    private String nombre;

    public Categoria(String nombre){
        this.nombre= nombre;
    }

    public String getNombre(){
        return nombre;
    }

    @Override
    public boolean equals(Object otraCategoria){
        if(this == otraCategoria){
            return true;
        }
        if(!(otraCategoria instanceof Categoria)){
            return false;
        }
        return Objects.equals(nombre,((Categoria)otraCategoria).nombre);
    }

    @Override
    public int hashCode(){
        return Objects.hash(nombre);
    }
}
