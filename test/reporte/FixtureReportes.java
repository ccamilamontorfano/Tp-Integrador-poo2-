package reporte;

import busqueda.Catalogo;
import catalogo.Categoria;
import catalogo.EntidadCatalogo;
import catalogo.PaqueteTuristico;
import catalogo.ServicioIndividual;
import reserva.*;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

// Datos compartidos por los tests de los reportes
class FixtureReportes {
    Categoria alojamiento = new Categoria("Alojamiento");
    Categoria excursion = new Categoria("Excursion");
    ServicioIndividual hotel = new ServicioIndividual("Hotel Central", "Hoteles SA", alojamiento, 15000f, "hotel", 10);
    ServicioIndividual resort = new ServicioIndividual("Resort Playa", "Hoteles SA", alojamiento, 30000f, "resort", 10);
    ServicioIndividual museo = new ServicioIndividual("Excursion Guiada Museo", "Museos SRL", excursion, 4000f, "museo", 20);
    PaqueteTuristico pack = new PaqueteTuristico("Pack Escapada", "pack", 10f, List.of(hotel, museo));
    Catalogo catalogo = new Catalogo();
    LocalDate desde = LocalDate.of(2026, 2, 1);
    LocalDate hasta = LocalDate.of(2026, 2, 28);
    List<Reserva> reservas;

    FixtureReportes() {
        catalogo.agregarItem(hotel);
        catalogo.agregarItem(resort);
        catalogo.agregarItem(museo);
        catalogo.agregarItem(pack);

        reservas = List.of(
                reserva(LocalDate.of(2026, 2, 8), 2, new Confirmada(), hotel, pack),
                reserva(LocalDate.of(2026, 2, 10), 1, new Finalizada(), hotel),
                reserva(LocalDate.of(2026, 2, 12), 4, new Cancelada(), hotel),          // cancelada: no cuenta
                reserva(LocalDate.of(2026, 2, 12), 4, new SolicitudPendiente(), hotel), // pendiente: no cuenta
                reserva(LocalDate.of(2026, 3, 1), 3, new Confirmada(), hotel));         // fuera del periodo

        // cupos ocupados: 7 en alojamiento y 1 en excursion dentro de febrero (marzo queda fuera del periodo)
        hotel.reservarCupo(LocalDate.of(2026, 2, 8), LocalDate.of(2026, 2, 9), 2);
        resort.reservarCupo(LocalDate.of(2026, 2, 10), LocalDate.of(2026, 2, 10), 3);
        museo.reservarCupo(LocalDate.of(2026, 2, 8), LocalDate.of(2026, 2, 8), 1);
        hotel.reservarCupo(LocalDate.of(2026, 3, 1), LocalDate.of(2026, 3, 2), 5);
    }

    private Reserva reserva(LocalDate inicio, int pasajeros, EstadoReserva estado, EntidadCatalogo... items) {
        Reserva reserva = mock(Reserva.class);
        when(reserva.getFechaInicio()).thenReturn(inicio);
        when(reserva.getCantPasajeros()).thenReturn(pasajeros);
        when(reserva.getEstado()).thenReturn(estado);
        when(reserva.getItems()).thenReturn(List.of(items));
        return reserva;
    }
}
