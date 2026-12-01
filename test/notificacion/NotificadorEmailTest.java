package notificacion;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reserva.*;

import static org.mockito.Mockito.*;

public class NotificadorEmailTest {
    private NotificadorEmail notificador;
    private MailSender mailSender;
    private Reserva reserva;

    // SETUP
    @BeforeEach
    public void setUp(){
        mailSender = mock(MailSender.class);
        notificador = new NotificadorEmail(mailSender);
        reserva = mock(Reserva.class);
        when(reserva.getEmailCliente()).thenReturn("cliente@email.com");
    }

    @Test
    public void siLaReservaEstaConfirmadaSeLeMandaUnEmailAlCliente(){
        // EXERCISE
        notificador.cambioEstado(reserva, new SolicitudPendiente(), new Confirmada());
        // VERIFY
        verify(mailSender).enviarMail(eq("cliente@email.com"), any(), any(), any());
    }

    @Test
    public void siLaReservaEstaEnCursoSeLeMandaUnEmailAlCliente(){
        // EXERCISE
        notificador.cambioEstado(reserva, new EnCheckIn(), new EnCurso());
        // VERIFY
        verify(mailSender).enviarMail(eq("cliente@email.com"), any(), any(), any());
    }

    @Test
    public void siLaReservaEstaFinalizadaSeLeMandaUnEmailAlCliente(){
        // EXERCISE
        notificador.cambioEstado(reserva, new EnCurso(),new Finalizada());
        // VERIFY
        verify(mailSender).enviarMail(eq("cliente@email.com"), any(), any(), any());
    }

    @Test
    public void siLaReservaEstaEnOtroEstadoNoSeLeMandaUnEmailAlCliente(){
        // EXERCISE
        notificador.cambioEstado(reserva, new Confirmada(),new Cancelada());
        // VERIFY
        verifyNoInteractions(mailSender);
    }

}
