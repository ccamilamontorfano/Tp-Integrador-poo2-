package notificacion;

import reserva.EstadoReserva;
import reserva.Reserva;

public interface ObserverReserva {
    public  void cambioEstado(Reserva reserva, EstadoReserva anterior, EstadoReserva nuevo) ;
}
