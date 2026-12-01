package notificacion;

import reserva.*;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class NotificadorEmail implements ObserverReserva {
    private MailSender mailSender;
    private static final Set<TipoEstado> estadosANotificar = EnumSet.of(TipoEstado.confirmada,TipoEstado.enCurso,TipoEstado.finalizada );

    public NotificadorEmail(MailSender mailSender){
        this.mailSender=mailSender;
    }

    public void cambioEstado(Reserva reserva, EstadoReserva anterior, EstadoReserva nuevo) {
       if(estadosANotificar.contains(nuevo.getTipo())){
           mailSender.enviarMail(reserva.getEmailCliente(),"Cambio el estado de tu reserva","Tu reserva esta "+ nuevo,null);
       }
    }
}
