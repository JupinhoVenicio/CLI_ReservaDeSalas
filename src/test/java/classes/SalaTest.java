package classes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SalaTest {
    @Test

    void deveCriarSalaComAtributosValidos() {
        Sala sala = new Sala("B5", 15, true);

        assertEquals("B5", sala.getNome());
        assertEquals(15, sala.getCapacidade());
        assertEquals(true, sala.temProjetor());
    }
    @Test

    void naoDeveTerSalaComNomeVazioOuNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            Sala sala1 = new Sala(null, 5, true);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Sala sala2 = new Sala("", 5, true);
        });
    }

    @Test

    void naoDeveTerSalaComCapacidadeMenorQue1() {
        assertThrows(IllegalArgumentException.class, () -> {
            Sala sala1 = new Sala("B1", 0, true);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Sala sala2 = new Sala("B2", -5, true);
        });
    }

    @Test

    void naoDeveValoresInvalidosAoEditarSala() {

        Sala sala = new Sala("B5", 2, false);
        assertThrows(IllegalArgumentException.class, () -> {
            sala.setNome(null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            sala.setCapacidade(0);
        });

    }
}
