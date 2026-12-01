package notificacion;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reserva.Cancelada;
import reserva.Confirmada;
import reserva.Reserva;
import reserva.SolicitudPendiente;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class ClubDeViajerosTest {
    private ClubDeViajeros club;
    private MailSender mailSender;
    private Reserva reserva;

    // SETUP
    @BeforeEach
    public void setUp(){
        mailSender = mock(MailSender.class);
        reserva = mock(Reserva.class);
        club = new ClubDeViajeros(mailSender);
    }

    @Test
    public void siLaReservaSeCancelaElCuponLlegaAlClienteDeLaReserva(){
        // EXERCISE
        club.cambioEstado(reserva,new Confirmada(),new Cancelada());
        // VERIFY
        verify(mailSender).enviarMail(eq("cami@email.com"), any(), any(), any());
    }

    @Test
    public void siLaReservaEstaConOtroEstadoElCuponNoEsEnviado(){
        // EXERCISE
        club.cambioEstado(reserva, new SolicitudPendiente(),new Confirmada());
        // VERIFY
        verifyNoInteractions(mailSender);
    }

}
