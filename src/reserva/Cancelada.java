package reserva;

import notificacion.TipoEstado;

public class Cancelada extends EstadoReserva {

    public Cancelada(){}

    @Override
    public TipoEstado getTipo(){
        return TipoEstado.cancelada;
    }
}
