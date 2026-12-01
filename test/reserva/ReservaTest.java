package reserva;

import catalogo.EntidadCatalogo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import traslado.Direccion;
import traslado.MetodoTraslado;
import notificacion.ObserverReserva;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

public class ReservaTest {
    private Reserva reserva;
    private int cantidadPasajeros;
    private LocalDate inicio;
    private LocalDate fin;
    private EstadoReserva estado;
    private EntidadCatalogo item;
    public List<EntidadCatalogo> items;
    private EntidadCatalogo itemA;
    private EntidadCatalogo itemB;
    private MetodoTraslado traslado;
    private Direccion direccion;
    private ObserverReserva observer;
    private ObserverReserva otroObserver;
    private EstadoReserva confirmada;

    // SETUP
    @BeforeEach
    public void setUp(){
        inicio = LocalDate.of(2026, 2, 8);
        fin = LocalDate.of(2026, 2, 12);
        cantidadPasajeros = 2;
        traslado = mock(MetodoTraslado.class);
        direccion = mock(Direccion.class);
        reserva = new Reserva(600f, inicio, fin, cantidadPasajeros, traslado, direccion, "cami@mail.com");
        estado = mock(EstadoReserva.class);
        reserva.setEstado(estado);
        item = mock(EntidadCatalogo.class);
        itemA = mock(EntidadCatalogo.class);
        itemB = mock(EntidadCatalogo.class);
        items = new ArrayList<>();
        observer = mock(ObserverReserva.class);
        otroObserver = mock(ObserverReserva.class);
        reserva.agregarObserver(observer);
        reserva.agregarObserver(otroObserver);
        confirmada = new Confirmada();
    }



    @Test
    public void unaReservaNuevaEstaEnEstadoSolicitudPendiente(){
        // SETUP
        Reserva reservaReal = new Reserva(600f, inicio, fin, cantidadPasajeros, traslado, direccion, "cami@mail.com");
        // EXERCISE
        EstadoReserva estadoReal = reservaReal.getEstado();
        // VERIFY
        assertInstanceOf(SolicitudPendiente.class, estadoReal);
    }

    @Test
    public void laReservaGuardaLaFechaDeInicio(){
        // EXERCISE
        LocalDate fecha = reserva.getFechaInicio();
        // VERIFY
        assertEquals(inicio, fecha);
    }

    @Test
    public void laReservaGuardaLaFechaDeFin(){
        // EXERCISE
        LocalDate fecha = reserva.getFechaFin();
        // VERIFY
        assertEquals(fin, fecha);
    }

    @Test
    public void laReservaGuardaLaCantidadDePasajeros(){
        // EXERCISE
        int cantidadObtenida = reserva.getCantPasajeros();
        // VERIFY
        assertEquals(2, cantidadObtenida);
    }

    @Test
    public void laReservaCalculaElCostoDeLosServicios(){
        // SETUP
        Reserva reservaReal = new Reserva(600f, inicio, fin, cantidadPasajeros, traslado, direccion, "cami@mail.com");
        when(itemA.getPrecioFinal()).thenReturn(10000f);
        when(itemB.getPrecioFinal()).thenReturn(20000f);
        reservaReal.agregarItem(itemA);
        reservaReal.agregarItem(itemB);
        // EXERCISE Y VERIFY
        assertEquals(30000f, reservaReal.getCostoServicios());
    }

    @Test
    public void laReservaDevuelveLosCuposALosItems(){
        // SETUP
        Reserva reservaReal = new Reserva(600f, inicio, fin, cantidadPasajeros, traslado, direccion, "cami@mail.com");
        reservaReal.agregarItem(itemA);
        reservaReal.agregarItem(itemB);
        // EXERCISE
        reservaReal.devolverCuposAItems();
        // VERIFY
        verify(itemA).devolverCupo(inicio, fin, cantidadPasajeros);
        verify(itemB).devolverCupo(inicio, fin, cantidadPasajeros);
    }


    @Test
    public void laReservaGuardaElCostoGestion(){
        // EXERCISE
        float costoTasas = reserva.getCostoGestion();
        // VERIFY
        assertEquals(600f, costoTasas);
    }


    @Test
    public void laReservaGuardaElVoucher(){
        // SETUP
        VoucherDeCredito voucher = new VoucherDeCredito(400f);
        reserva.setVoucher(voucher);
        // EXERCISE
        VoucherDeCredito unVoucher = reserva.getVoucher();
        // VERIFY
        assertEquals(voucher, unVoucher);
    }

    @Test
    public void alConfirmarLaReservaLeDelegaAlEstado(){
        // EXERCISE
        reserva.confirmar();
        // VERIFY
        verify(estado).confirmar(reserva);
    }

    @Test
    public void alIniciarLaReservaLeDelegaAlEstado(){
        // EXERCISE
        reserva.iniciar();
        // VERIFY
        verify(estado).iniciar(reserva);
    }

    @Test
    public void alHacerCheckInLaReservaLeDelegaAlEstado(){
        // EXERCISE
        reserva.hacerCheckIn();
        // VERIFY
        verify(estado).hacerCheckIn(reserva);
    }

    @Test
    public void alFinalizarLaReservaLeDelegaAlEstado(){
        // EXERCISE
        reserva.finalizar();
        // VERIFY
        verify(estado).finalizar(reserva);
    }

    @Test
    public void alCancelarLaReservaLeDelegaAlEstado(){
        // EXERCISE
        reserva.cancelar();
        // VERIFY
        verify(estado).cancelar(reserva);
    }

    @Test
    public void alQuitarUnItemLaReservaLeDelegaAlEstado(){
        // EXERCISE
        reserva.quitarItem(item);
        // VERIFY
        verify(estado).quitarItem(item, reserva);
    }

    @Test
    public void alAgregarUnItemLaReservaLeDelegaAlEstado(){
        // EXERCISE
        reserva.agregarItem(item);
        // VERIFY
        verify(estado).agregarItem(item, reserva);
    }

    @Test
    public void comprobarDireccion() {
        assertEquals(direccion, reserva.getDireccion());
    }

    @Test
    public void calculaElValorTotal() {
        itemA = mock(EntidadCatalogo.class);
        itemB = mock(EntidadCatalogo.class);

        when(itemA.getPrecioFinal()).thenReturn(10000f);
        when(itemB.getPrecioFinal()).thenReturn(20000f);

        reserva.getItems().add(itemA);
        reserva.getItems().add(itemB);

        assertEquals(30600f, reserva.valorTotal());
    }

    @Test
    public void elCostoDeServiciosEsCeroCuandoNoHayItems() {
        assertEquals(0f, reserva.getCostoServicios());
    }

    @Test
    public void elValorTotalEsIgualAlCostoDeGestionCuandoNoHayItems() {
        assertEquals(600f, reserva.valorTotal());
    }

    @Test
    public void sePuedeCambiarElMetodoDeTraslado() {
        MetodoTraslado nuevoTraslado = mock(MetodoTraslado.class);

        reserva.setMetodoTraslado(nuevoTraslado);
        assertEquals(nuevoTraslado,reserva.getMetodoTraslado());
    }

    @Test
    public void alCambiarDeEstadoSeLeAvisaAlObserver(){
        // EXERCISE
        reserva.setEstado(confirmada);
        // VERIFY
        verify(observer).cambioEstado(reserva,estado,confirmada);
    }

    @Test
    public void alCambiarDeEstadoSeLeAvisaATodosLosObserverQueHayan(){
        // EXERCISE
        reserva.setEstado(confirmada);
        // VERIFY
        verify(observer).cambioEstado(reserva,estado,confirmada);
        verify(otroObserver).cambioEstado(reserva,estado,confirmada);
    }

    @Test
    public void unObserverEliminadoNoRecibeAvisos(){
        // SETUP
        reserva.eliminarObserver(observer);
        // EXERCISE
        reserva.setEstado(confirmada);
        // VERIFY
        verify(observer, never()).cambioEstado(any(),any(),any());
    }

    @Test
    public void laReservaGeneraElComprobanteFiscalYElVoucher(){
        // EXERCISE
        reserva.generarComprobantes();
        // VERIFY
        assertEquals(reserva, reserva.getComprobanteFiscal().getReserva());
        assertEquals(LocalDate.now(), reserva.getComprobanteFiscal().getFechaEmision());
        assertEquals(reserva, reserva.getVoucherFactura().getReserva());
        assertEquals(LocalDate.now(), reserva.getVoucherFactura().getFechaEmision());
    }

    @Test
    public void alCambiarElMetodoDeTrasladoSeLeIndicaQueReserveLugar(){
        MetodoTraslado nuevoTraslado = mock(MetodoTraslado.class);
        reserva.setMetodoTraslado(nuevoTraslado);
        verify(nuevoTraslado).reservarLugar();
    }
}
