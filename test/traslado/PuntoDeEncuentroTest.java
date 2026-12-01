package traslado;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reserva.Reserva;

import java.time.LocalDate;

public class PuntoDeEncuentroTest {

    private PuntoDeEncuentro punto;

    @BeforeEach
    public void setUp() {
        punto = new PuntoDeEncuentro();
    }

    @Test
    public void testCalcularCosto() {
        assertEquals(0f, punto.calcularCosto(mock(Reserva.class)));
    }

    @Test
    public void siempreHayGuiasAlPrincipio() {
        assertTrue(punto.hayCupo());
    }

    @Test
    public void reservarLugarDescuentaUnGuia() {
        for(int i =0; i < 9; i++){
            punto.reservarLugar();
        }
        assertTrue(punto.hayCupo());
        punto.reservarLugar();
        assertFalse(punto.hayCupo());
    }

    @Test
    public void descontarUnGuiaNoHaceNadaCuandoNoHayCupo() {
        for (int i = 0; i < 10; i++) {
            punto.descontarGuia();
        }
        punto.descontarGuia();;
        assertFalse(punto.hayCupo());
    }
}




