package notificacion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reserva.Cancelada;
import reserva.EnCurso;
import reserva.Reserva;
import reserva.Finalizada;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

class GeneradorDeFacturaTest {

    private GeneradorDeFactura generador;
    private Reserva reserva;

    // SETUP
    @BeforeEach
    public void setUp(){
        generador = new GeneradorDeFactura();
        reserva = mock(Reserva.class);
    }

    @Test
    public void siLaReservaQuedaFinalizadaSeGeneranLosComprobantes(){
        // EXERCISE
        generador.cambioEstado(reserva,new EnCurso(),new Finalizada());
        // VERIFY
        assertEquals(reserva,generador.getComprobante(reserva).getReserva());
        assertEquals(LocalDate.now(),generador.getComprobante(reserva).getFechaEmision());
        assertEquals(reserva,generador.getVoucher(reserva).getReserva());
        assertEquals(LocalDate.now(),generador.getVoucher(reserva).getFechaEmision());
    }

    @Test
    public void siLaReservaQuedaEnOtroEstadoNoSeGeneranLosComprobantes(){
        // EXERCISE
        generador.cambioEstado(reserva,new EnCurso(),new Cancelada());
        // VERIFY
        assertNull(generador.getComprobante(reserva));
        assertNull(generador.getVoucher(reserva));
    }

}