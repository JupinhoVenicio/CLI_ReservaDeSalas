package classes;

import java.time.LocalDate;

import java.time.format.DateTimeFormatter;
import java.time.LocalTime;

public class Reserva {

    private final Sala sala;
    private final LocalDate data;
    private final LocalTime horarioInicio;
    private final LocalTime horarioFim;
    private static final DateTimeFormatter dataFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter horarioFormatter = DateTimeFormatter.ofPattern("HH'h'mm");

    @Override
    public String toString() {
        return String.format("Data: %s%n\tSala: %s%n\tHorário: %s às %s", data.format(dataFormatter),
                sala.getNome(),

                horarioInicio.format(horarioFormatter),
                horarioFim.format(horarioFormatter));
    }

    public Reserva(Sala sala, LocalDate data, LocalTime horarioInicio, LocalTime horarioFim) {
        if (sala == null) {
            throw new IllegalArgumentException("\nErro: Reserva precisa ser vinculada a uma sala.");
        }
        this.sala = sala;

        if (data == null) {
            throw new IllegalArgumentException("\nErro: Data não encontrada. Verifique a data.");
        }
        if (data.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("\nEntrada Inválida: Data não pode ser no passado.");
        }
        this.data = data;

        if (horarioInicio == null || horarioFim == null) {
            throw new IllegalArgumentException("\nErro: Horário não encontrado. Verifique o H de inicio e fim.");
        }
        if (horarioInicio.isAfter(horarioFim)) {
            throw new IllegalArgumentException(
                    "\nEntrada Inválida: Horário de inicio não pode ser depois que o horário de fim.");
        } else if (horarioInicio.equals(horarioFim)) {
            throw new IllegalArgumentException(
                    "\nEntrada Inválida: Horário de início e o horário de fim não podem ser iguais.");
        } else if (data.isEqual(LocalDate.now()) && horarioInicio.isBefore(LocalTime.now())) {
            throw new IllegalArgumentException("\nEntrada Inválida: Horário de início não pode ser no passado.");
        }
        this.horarioInicio = horarioInicio;
        this.horarioFim = horarioFim;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHorarioInicio() {
        return horarioInicio;
    }

    public LocalTime getHorarioFim() {
        return horarioFim;
    }

    public Sala getSala() {
        return sala;
    }

}
