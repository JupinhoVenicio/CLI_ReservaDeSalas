package classes;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GerenciadorDeSalasTest {
    private GerenciadorDeSalas gerenciador;

    @BeforeEach

    void setup() {
        gerenciador = new GerenciadorDeSalas();

    }

    @Test

    void adicionarSalaEmGerenciadorVazioIgual1() {
        Sala sala = new Sala("B5", 5, false);
        gerenciador.registrarSala(sala);

        assertEquals(1, gerenciador.getSalasTotaisSize());
    }

    @Test

    void removerSalaEmGerenciadorCom1Igual0() {
        Sala sala = new Sala("B5", 5, false);
        gerenciador.registrarSala(sala);
        gerenciador.removerSala(sala);

        assertTrue(gerenciador.nenhumaSala());
    }

    @Test

    void removerSalaComReservaException() {
        Sala sala = new Sala("B5", 5, false);
        gerenciador.registrarSala(sala);
        gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(16, 30), LocalTime.of(18, 30));

        assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.removerSala(sala);
        });
    }

    @Test

    void deveRemoverSalaAposRemoverReserva() {
        Sala sala = new Sala("B5", 5, false);
        gerenciador.registrarSala(sala);
        gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(16, 30), LocalTime.of(18, 30));
        gerenciador.desreservar(gerenciador.getAtributosDaReserva(0));

        assertDoesNotThrow(() -> {
            gerenciador.removerSala(sala);
        });
    }

    @Test void naoDeveTerSalaComMesmoNome(){
        Sala sala = new Sala("B5", 5, false);
        gerenciador.registrarSala(sala);
        assertThrows(IllegalArgumentException.class,()-> {gerenciador.registrarSala("B5", 10, true);});
    }

    @Test

    void horarioEncostadoEmOutraReserva() {
        Sala sala = new Sala("B5", 5, false);
        gerenciador.registrarSala(sala);
        gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(16, 30), LocalTime.of(18, 30));

        assertDoesNotThrow(() -> {
            gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(18, 30), LocalTime.of(19, 30));
        });

        assertDoesNotThrow(() -> {
            gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(14, 30), LocalTime.of(16, 30));
        });

        assertEquals(3, gerenciador.getSalasReservadasSize());
    }

    @Test

    void horarioConflitanteDeReservasNoMeio() {
        Sala sala = new Sala("B5", 5, false);
        gerenciador.registrarSala(sala);
        gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(16, 30), LocalTime.of(18, 30));

        assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(17, 30), LocalTime.of(19, 30));
        });

        assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(15, 30), LocalTime.of(17, 30));
        });

        assertEquals(1, gerenciador.getSalasReservadasSize());
    }

    @Test

    void devePermitirReservasEmMesmoHorarioMasSalasOuHorariosDiferentes() {
        Sala sala1 = new Sala("B5", 5, false);
        Sala sala2 = new Sala("B6", 10, true);
        gerenciador.registrarSala(sala1);
        gerenciador.registrarSala(sala2);
        gerenciador.reservar(sala1, LocalDate.now().plusDays(1), LocalTime.of(16, 30), LocalTime.of(18, 30));

        assertDoesNotThrow(() -> {
            gerenciador.reservar(sala2, LocalDate.now().plusDays(1), LocalTime.of(16, 30), LocalTime.of(18, 30));
        });

        assertDoesNotThrow(() -> {
            gerenciador.reservar(sala1, LocalDate.now().plusDays(2), LocalTime.of(16, 30), LocalTime.of(18, 30));
        });

        assertEquals(3, gerenciador.getSalasReservadasSize());
    }

    @Test

    void editarReservaNaoConflitaComReservaAntiga() {
        Sala sala = new Sala("B5", 5, false);
        gerenciador.registrarSala(sala);
        gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(16, 0), LocalTime.of(18, 0));

        assertDoesNotThrow( () -> {
            gerenciador.editarReserva(gerenciador.getAtributosDaReserva(0), gerenciador.getAtributosDaReserva(0).getData(), LocalTime.of(16,30), LocalTime.of(18,30));;
        });
        assertEquals(LocalTime.of(16, 30), gerenciador.getAtributosDaReserva(0).getHorarioInicio());
    }

}
