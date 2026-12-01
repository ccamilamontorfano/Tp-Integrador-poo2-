package busqueda;

import catalogo.EntidadCatalogo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class CriteriosCompuestosTest {
    private EntidadCatalogo item;
    private CriterioBusqueda cumple;
    private CriterioBusqueda noCumple;

    @BeforeEach
    public void setUp(){
        item = mock(EntidadCatalogo.class);
        cumple = mock(CriterioBusqueda.class);
        noCumple=mock(CriterioBusqueda.class);
        when(cumple.cumple(item)).thenReturn(true);
        when(noCumple.cumple(item)).thenReturn(false);
    }

    @Test
    public void alANDSeCumpleSiSeCumplenTodosLosCriterios(){
        assertTrue(new CriterioAND(cumple,cumple).cumple(item));
    }

    @Test
    public void elANDNoSeCumpleSiFallaAlgunCriterio(){
        assertFalse(new CriterioAND(cumple,noCumple).cumple(item));
    }

    @Test
    public void elORSeCumpleSiSeCumpleAlgunCriterio(){
        assertTrue(new CriterioOR(noCumple,cumple).cumple(item));
    }

    @Test
    public void elOrNoSeCumpleSiNoSeCumpleNingunCriterio(){
        assertFalse(new CriterioOR(noCumple,noCumple).cumple(item));
    }

    @Test
    public void elNOTInvierteElResultadoDelCriterio(){
        assertFalse(new CriterioNOT(cumple).cumple(item));
        assertTrue(new CriterioNOT(noCumple).cumple(item));
    }

    @Test
    public void losriteriosCompuestosSePuedenAnidar(){
        CriterioBusqueda anidado = new CriterioOR(new CriterioAND(cumple,new CriterioNOT(noCumple)),noCumple);
        assertTrue(anidado.cumple(item));
    }
}
