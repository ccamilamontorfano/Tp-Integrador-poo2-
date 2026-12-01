package reporte;

import busqueda.Catalogo;
import catalogo.EntidadCatalogo;
import notificacion.TipoEstado;
import reserva.Reserva;

import java.time.LocalDate;
import java.util.*;

public class ReporteServicioMasReservado implements Reporte{
    private Catalogo catalogo;
    private List<Reserva> reservas;
    private LocalDate desde;
    private LocalDate hasta;

    public ReporteServicioMasReservado(Catalogo catalogo,List<Reserva> reservas,LocalDate desde,LocalDate hasta){
        this.catalogo = catalogo;
        this.reservas = reservas;
        this.desde = desde;
        this.hasta = hasta;
    }

    public String getTitulo(){
        return "Servicios mas reservados";
    }

    public LocalDate getDesde(){
        return desde;
    }

    public LocalDate getHasta(){
        return hasta;
    }

    public void aceptar(VisitorReporte visitor){
        visitor.visitarServicioMasReservado(this);
    }

    public List<FilaServicioResevado> getFilas(){
        Map<EntidadCatalogo,Integer> unidades = new LinkedHashMap<>();
        Map<EntidadCatalogo,Float> montos = new LinkedHashMap<>();
        for(EntidadCatalogo item : catalogo.getItems()){
            unidades.put(item,0);
            montos.put(item,0f);
        }for(Reserva reserva :reservas){
            if(!cuentaComoVenta(reserva)){
                continue;
            }
            for(EntidadCatalogo item:reserva.getItems()){
                if(unidades.containsKey(item)){
                    unidades.merge(item,reserva.getCantPasajeros(),Integer::sum);
                    montos.merge(item,item.getPrecioFinal()* reserva.getCantPasajeros(),Float::sum);
                }
            }
        }
        List<FilaServicioResevado> filas = new ArrayList<>();
        for(EntidadCatalogo item : unidades.keySet()){
            int vendidas = unidades.get(item);
            float promedio = vendidas == 0 ? 0 : montos.get(item)/vendidas;
            filas.add(new FilaServicioResevado(item.getNombre(),vendidas,item.getPrecioBase(),promedio));
        }
        filas.sort(Comparator.comparingInt(FilaServicioResevado ::unidades).reversed().thenComparing(FilaServicioResevado :: nombre));
        return filas;
    }

    private boolean cuentaComoVenta(Reserva reserva){
        TipoEstado tipo = reserva.getEstado().getTipo();
        System.out.println(tipo + "|" + reserva.getFechaInicio());
        boolean confirmada = tipo != TipoEstado.solicitudPendiente&& tipo != TipoEstado.cancelada;
        LocalDate inicio = reserva.getFechaInicio();
        return confirmada && !inicio.isBefore(desde) && !inicio.isAfter(hasta);
    }
}

