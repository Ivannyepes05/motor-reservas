package com.reservas.servicio;

import com.reservas.excepciones.ReservaNoEncontradaException;
import com.reservas.excepciones.SinDisponibilidadException;
import com.reservas.modelo.Cliente;
import com.reservas.modelo.EstadoReserva;
import com.reservas.modelo.Mesa;
import com.reservas.modelo.Reserva;
import com.reservas.modelo.Restaurante;
import com.reservas.repositorio.ReservaRepositoryEnMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.reservas.excepciones.FueraDeHorarioException;
import com.reservas.modelo.Turno;
import java.time.LocalDate;
import java.time.LocalTime;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ReservaServiceTest {

    private static final LocalDateTime VIERNES_21H = LocalDateTime.of(2027, 1, 15, 21, 0);
    private static final LocalDate VIERNES = LocalDate.of(2027,1,15);

    private ReservaService servicio;
    private final Cliente ana = new Cliente("Ana", "600111222");
    private final Cliente luis = new Cliente("Luis", "600333444");

    @BeforeEach
    void setUp() {
        Restaurante bar = new Restaurante(
                "Bar de prueba",
                List.of(new Mesa(1, 2), new Mesa(2, 4), new Mesa(3, 8)),
                Duration.ofMinutes(90),
                List.of(
                        new Turno(LocalTime.of(13,0), LocalTime.of(16,0)),
                        new Turno(LocalTime.of(20,0),LocalTime.of(23,30))
                ));
        servicio = new ReservaService(bar, new ReservaRepositoryEnMemoria());
    }

    @Test
    void reservaLaMesaMasPequenaQueCabe() {
        Reserva reserva = servicio.reservar(ana, 3, VIERNES_21H);
        assertEquals(2, reserva.getMesa().numero()); // la de 4, no la de 8
    }

    @Test
    void siLaMesaIdealEstaOcupadaUsaLaSiguiente() {
        servicio.reservar(ana, 2, VIERNES_21H);              // ocupa la mesa 1
        Reserva segunda = servicio.reservar(luis, 2, VIERNES_21H);
        assertEquals(2, segunda.getMesa().numero());
    }

    @Test
    void noPermiteReservasSolapadasCuandoNoQuedanMesas() {
        servicio.reservar(ana, 8, VIERNES_21H);
        // 22:00 se solapa con 21:00-22:30
        assertThrows(SinDisponibilidadException.class,
                () -> servicio.reservar(luis, 8, VIERNES_21H.plusHours(1)));
    }

    @Test
    void franjasContiguasNoSeSolapan() {
        servicio.reservar(ana, 8, VIERNES.atTime(13,0));              // 21:00 - 22:30
        Reserva siguiente = servicio.reservar(luis, 8, VIERNES.atTime(14,30)); // 22:30
        assertEquals(3, siguiente.getMesa().numero());
    }

    @Test
    void grupoDemasiadoGrandeNoTieneMesa() {
        assertThrows(SinDisponibilidadException.class,
                () -> servicio.reservar(ana, 10, VIERNES_21H));
    }

    @Test
    void cancelarLiberaLaMesa() {
        Reserva reserva = servicio.reservar(ana, 8, VIERNES_21H);
        servicio.cancelar(reserva.getId());

        assertEquals(EstadoReserva.CANCELADA, reserva.getEstado());
        assertDoesNotThrow(() -> servicio.reservar(luis, 8, VIERNES_21H));
    }

    @Test
    void cancelarDosVecesFalla() {
        Reserva reserva = servicio.reservar(ana, 2, VIERNES_21H);
        servicio.cancelar(reserva.getId());
        assertThrows(IllegalStateException.class, () -> servicio.cancelar(reserva.getId()));
    }

    @Test
    void cancelarReservaInexistenteFalla() {
        assertThrows(ReservaNoEncontradaException.class, () -> servicio.cancelar(UUID.randomUUID()));
    }

    @Test
    void reservaALaHoraDeAperturaFunciona(){
        assertDoesNotThrow(() -> servicio.reservar(ana, 2, VIERNES.atTime(13,0)));
    }

    @Test
    void ultimaReservaDeLaCenaQueAcabaJustoAlCerrarFunciona() {
        assertDoesNotThrow(() -> servicio.reservar(ana, 2, VIERNES.atTime(22, 0)));
    }

    @Test
    void reservaEntreTurnosFalla() {
        assertThrows(FueraDeHorarioException.class,
                () -> servicio.reservar(ana, 2, VIERNES.atTime(17, 0)));
    }

    @Test
    void reservaDeMadrugadaFalla() {
        assertThrows(FueraDeHorarioException.class,
                () -> servicio.reservar(ana, 2, VIERNES.atTime(2, 0)));
    }

    @Test
    void reservaQueAcabaTrasElCierreDeMediodiaFalla() {
        assertThrows(FueraDeHorarioException.class,
                () -> servicio.reservar(ana, 2, VIERNES.atTime(15, 0)));
    }

    @Test
    void reservaQueAcabaTrasElCierreDeNocheFalla() {
        assertThrows(FueraDeHorarioException.class,
                () -> servicio.reservar(ana, 2, VIERNES.atTime(23, 0)));
    }
}
