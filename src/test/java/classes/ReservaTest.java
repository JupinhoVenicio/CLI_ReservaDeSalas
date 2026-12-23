package classes;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;

public class ReservaTest {
    @Test

    void deveCriarReservaComAtributosValidos() {
        Sala sala = new Sala("B5", 15, true);
        Reserva reserva = new Reserva(sala, LocalDate.of(2030, 12, 10), LocalTime.of(10, 0), LocalTime.of(12, 0));

        assertEquals(sala, reserva.getSala());
        assertEquals("B5", reserva.getSala().getNome());
        assertEquals(LocalDate.of(2030, 12, 10), reserva.getData());
        assertEquals(LocalTime.of(10, 0), reserva.getHorarioInicio());
        assertEquals(LocalTime.of(12, 0), reserva.getHorarioFim());
    }

    @Test

    void naoDeveTerReservaSemSala() {
        assertThrows(IllegalArgumentException.class, () -> {
            Reserva reserva = new Reserva(null, LocalDate.of(2030, 12, 10), LocalTime.of(10, 0), LocalTime.of(12, 0));
        });

    }

    @Test

    void naoDeveTerReservaSemDataOuHorario() {
        Sala sala = new Sala("B5", 15, true);
        assertThrows(IllegalArgumentException.class, () -> {
            Reserva reserva = new Reserva(sala, null, LocalTime.of(10, 0), LocalTime.of(12, 0));
        });

        assertThrows(IllegalArgumentException.class, () -> {
            Reserva reserva = new Reserva(sala, LocalDate.of(2030, 12, 10), null, LocalTime.of(12, 0));
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Reserva reserva = new Reserva(sala, LocalDate.of(2030, 12, 10), LocalTime.of(10, 0), null);
        });
    }

    @Test

    void naoDeveTerHorarioDeInicioDepoisOuIgualAoDoFim() {

        Sala sala = new Sala("B5", 2, false);
        assertThrows(IllegalArgumentException.class, () -> {
            Reserva reserva = new Reserva(sala, LocalDate.of(2030, 12, 10), LocalTime.of(14, 0), LocalTime.of(12, 0));

        });
        assertThrows(IllegalArgumentException.class, () -> {
            Reserva reserva = new Reserva(sala, LocalDate.of(2030, 12, 10), LocalTime.of(12, 0), LocalTime.of(12, 0));

        });

    }

    @Test

    void naoDeveTerDataOuHorarioHojeNoPassado() {

        Sala sala = new Sala("B5", 2, false);
        assertThrows(IllegalArgumentException.class, () -> {
            new Reserva(sala, LocalDate.now().minusDays(1), LocalTime.of(10, 0), LocalTime.of(12, 0));
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Reserva reserva = new Reserva(sala, LocalDate.now(), LocalTime.of(0, 0), LocalTime.of(0, 1));

        });

    }

    @Test

    void deveTerReservaComHorarioNoPassadoMasDataDiferente() {

        Sala sala = new Sala("B5", 2, false);

        assertDoesNotThrow(() -> {
            new Reserva(sala, LocalDate.now().plusDays(31), LocalTime.of(0, 0), LocalTime.of(2, 0));
        });
    }
}
