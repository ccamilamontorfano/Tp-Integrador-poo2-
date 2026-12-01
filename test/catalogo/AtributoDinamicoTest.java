package catalogo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AtributoDinamicoTest {

    private AtributoDinamico atributo;
    private TipoValor tipo;
    private AtributoDinamico opcional;

    @BeforeEach
    public void setUp() {
        tipo = mock(TipoValor.class);
        atributo = new AtributoDinamico("Capacidad", true, tipo);
        opcional = new AtributoDinamico("Capacidad",false,tipo);
    }

    @Test
    public void constructoFuncionaCorrectamente() {
        assertEquals("Capacidad", atributo.getNombre());
        assertTrue(atributo.getObligatorio());
        assertEquals(tipo, atributo.getTipo());
    }

    @Test
    public void sePuedeAsignarUnValor() {
        atributo.setValor(20);

        when(tipo.esValido(20)).thenReturn(true);
        assertTrue(atributo.esValido());
    }

    @Test
    public void unAtributoObligatorioSinValorNoEsValido() {
        assertFalse(atributo.esValido());
        verify(tipo, never()).esValido(any());
    }

    @Test
    public void unAtributoOpcionalSinValorEsValido() {
        assertTrue(opcional.esValido());
        verify(tipo, never()).esValido(any());
    }

    @Test
    public void unAtributoConValorValidoEsValido() {
        atributo.setValor(20);

        when(tipo.esValido(20)).thenReturn(true);
        assertTrue(atributo.esValido());
        verify(tipo).esValido(20);
    }

    @Test
    public void unAtributoConValorInvalidoNoEsValido() {
        atributo.setValor("texto");

        when(tipo.esValido("texto")).thenReturn(false);
        assertFalse(atributo.esValido());
        verify(tipo).esValido("texto");
    }

    @Test
    public void unAtributoOpcionalConValorInvalidoNoEsValido() {
            opcional.setValor("texto");

            when(tipo.esValido("texto")).thenReturn(false);
            assertFalse(opcional.esValido());
    }
}

