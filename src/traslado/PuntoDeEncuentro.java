package traslado;

import reserva.Reserva;

import java.time.LocalDate;

public class PuntoDeEncuentro implements MetodoTraslado {
    private int cuposDeGuias = 10;

    public PuntoDeEncuentro(){}

    public float calcularCosto(Reserva reserva) {
        return 0;
    }

    public boolean hayCupo(){
        return this.cuposDeGuias>0;
    }

    public void descontarGuia(){
        if(this.hayCupo()){
            this.cuposDeGuias--;
        }
    }

    @Override
    public void reservarLugar(){
        this.descontarGuia();
    }
}
