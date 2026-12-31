package classes;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import repository.InMemoryReservaRepository;
import repository.InMemorySalaRepository;



public class GerenciadorDeSalasTest {
    private GerenciadorDeSalas gerenciador;
    

    @BeforeEach

    void setup() {

        InMemoryReservaRepository inMemoryReservaRepository = new InMemoryReservaRepository();
        InMemorySalaRepository inMemorySalaRepository = new InMemorySalaRepository();

        gerenciador = new GerenciadorDeSalas(inMemoryReservaRepository, inMemorySalaRepository);

        
       

    }

    @Test

    void adicionarSalaEmGerenciadorVazioIgual1() {
        
        
        gerenciador.registrarSala("B5", 5, false);
        

        assertEquals(1, gerenciador.getSalasTotaisSize());
    }

    @Test

    void removerSalaEmGerenciadorCom1Igual0() {
        
        gerenciador.registrarSala("B5", 5, false);
        Sala sala = gerenciador.getSalaList().get(0);
        gerenciador.removerSala(sala);

        assertTrue(gerenciador.nenhumaSala());
    }

    @Test

    void removerSalaComReservaException() {
        gerenciador.registrarSala("B5", 5, false);
        Sala sala = gerenciador.getSalaList().get(0);
        gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(16, 30), LocalTime.of(18, 30));

        assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.removerSala(sala);
        });
    }

    @Test

    void deveRemoverSalaAposRemoverReserva() {
        gerenciador.registrarSala("B5", 5, false);
        Sala sala = gerenciador.getSalaList().get(0);
        gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(16, 30), LocalTime.of(18, 30));
        gerenciador.desreservar(gerenciador.getAtributosDaReserva(0));

        assertDoesNotThrow(() -> {
            gerenciador.removerSala(sala);
        });
    }

    @Test
    void naoDeveTerSalaComMesmoNome() {
        gerenciador.registrarSala("B5", 5, false);
        
        assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.registrarSala("B5", 10, true);
        });
    }

    @Test

    void horarioEncostadoEmOutraReserva() {
        gerenciador.registrarSala("B5", 5, false);
        Sala sala = gerenciador.getSalaList().get(0);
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
        gerenciador.registrarSala("B5", 5, false);
        Sala sala = gerenciador.getSalaList().get(0);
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
        
        
        gerenciador.registrarSala("B5", 5, false);
        Sala sala1 = gerenciador.getSalaList().get(0);
        gerenciador.registrarSala("B6", 10, true);
        Sala sala2 = gerenciador.getSalaList().get(1);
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
        gerenciador.registrarSala("B5", 5, false);
        Sala sala = gerenciador.getSalaList().get(0);
        gerenciador.reservar(sala, LocalDate.now().plusDays(1), LocalTime.of(16, 0), LocalTime.of(18, 0));

        assertDoesNotThrow(() -> {
            gerenciador.editarReserva(gerenciador.getAtributosDaReserva(0),
                    gerenciador.getAtributosDaReserva(0).getData(), LocalTime.of(16, 30), LocalTime.of(18, 30));
            ;
        });
        assertEquals(LocalTime.of(16, 30), gerenciador.getAtributosDaReserva(0).getHorarioInicio());
    }

}
