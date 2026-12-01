package busqueda;

import catalogo.Categoria;
import catalogo.EntidadCatalogo;
import net.bytebuddy.asm.Advice;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.beans.Transient;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class CriteriosSimplesTest {
    private EntidadCatalogo item;

    @BeforeEach
    public void setUp(){
        item = mock(EntidadCatalogo.class);
    }

    @Test
    public void elCriterioPorNombreNoDistingueMayusculas(){
        when(item.getNombre()).thenReturn("Hotel Central");

        assertTrue(new CriterioPorNombre("hotel").cumple(item));
        assertTrue(new CriterioPorNombre("CENTRAL").cumple(item));
    }

    @Test
    public void elCriterioPorNombreNoSeCumpleSiElNombreNoContieneElTexto(){
        when(item.getNombre()).thenReturn("Hotel Central");
        assertFalse(new CriterioPorNombre("resort").cumple(item));
    }

    @Test
    public void elCriterioPorPrecioMaximoSeCumpleSiElPrecioBaseEsMenorOIgual(){
        when(item.getPrecioBase()).thenReturn(20000f);
        assertTrue(new CriterioPorPrecioMaximo(20000f).cumple(item));
        assertTrue(new CriterioPorPrecioMaximo(25000f).cumple(item));
    }

    @Test
    public void elCriterioPorPrecioMaximoNoSeCumpleSiElPrecioBaseLoSupera(){
        when(item.getPrecioBase()).thenReturn(20000f,5f);
        assertFalse(new CriterioPorPrecioMaximo(20000f).cumple(item));
    }

    @Test
    public void elCriterioPorCategoriaSeCumpleSiElItemTieneLaCategoria(){
        Categoria alojamiento = new Categoria("Alojamiento");
        when(item.tieneCategoria(alojamiento)).thenReturn(true);
        assertTrue(new CriterioPorCategoria(alojamiento).cumple(item));
        assertFalse(new CriterioPorCategoria(new Categoria("vuelo")).cumple(item));
    }

    @Test
    public void elCriterioPorDisponibilidadSeCumpleSiElItemTieneCupo(){
        LocalDate inicio = LocalDate.of(2026,2,8);
        LocalDate fin = LocalDate.of(2026,2,12);
        when(item.tieneCupo(inicio,fin,2)).thenReturn(true);
        assertTrue(new CriterioPorDisponibilidad(inicio,fin,2).cumple(item));
        assertFalse(new CriterioPorDisponibilidad(inicio,fin,5).cumple(item));
    }

}
