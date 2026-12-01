package notificacion;

import reserva.EstadoReserva;
import reserva.Finalizada;
import reserva.Reserva;

import java.util.HashMap;
import java.util.Map;

public class GeneradorDeFactura implements ObserverReserva {
    private Map<Reserva,ComprobanteFiscal> comprobantes;
    private Map<Reserva, Voucher> vouchers;

    public GeneradorDeFactura(){
        this.comprobantes = new HashMap<>();
        this.vouchers = new HashMap<>();
    }

    public void cambioEstado(Reserva reserva, EstadoReserva anterior, EstadoReserva nuevo) {
        if(nuevo.getTipo() == TipoEstado.finalizada){
            comprobantes.put(reserva,new ComprobanteFiscal(reserva));
            vouchers.put(reserva,new Voucher(reserva));
        }
    }

    public ComprobanteFiscal getComprobante(Reserva reserva){
        return comprobantes.get(reserva);
    }

    public Voucher getVoucher(Reserva reserva){
        return vouchers.get(reserva);
    }

}
