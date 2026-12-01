package traslado;

import reserva.Reserva;

public interface MetodoTraslado {
    float calcularCosto(Reserva reserva);
    default void reservarLugar(){};
}
