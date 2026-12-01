package notificacion;

import reserva.Cancelada;
import reserva.EstadoReserva;
import reserva.Reserva;

import java.util.ArrayList;
import java.util.List;

public class ClubDeViajeros implements ObserverReserva {
    private MailSender mailSender;

    public ClubDeViajeros(MailSender mailSender){
        this.mailSender = mailSender;
    }

    public void cambioEstado(Reserva reserva, EstadoReserva anterior, EstadoReserva nuevo) {
        if(nuevo.getTipo() == TipoEstado.cancelada){
            mailSender.enviarMail(reserva.getEmailCliente(), "Reserva cancelada", "Tenes un 5% de descuento en tu proxima reserva",null);
        }
    }
}
