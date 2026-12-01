package reserva;

import notificacion.TipoEstado;

public class Finalizada extends EstadoReserva {

    public Finalizada(){}

    @Override
    public TipoEstado getTipo(){
        return TipoEstado.finalizada;
    }
}
