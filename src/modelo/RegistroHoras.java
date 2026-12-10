package modelo;

import excecao.HorarioInvalidoException;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public final class RegistroHoras {

    private static final LocalTime ENTRADA_MINIMA = LocalTime.of(6, 0);
    private static final LocalTime SAIDA_MAXIMA = LocalTime.of(22, 0);

    private static final Duration INTERVALO_ALMOCO = Duration.ofHours(1);
    private static final Duration JORNADA_PADRAO = Duration.ofHours(8);

    private final LocalDate data;
    private final LocalTime horarioEntrada;
    private final LocalTime horarioSaida;

    public RegistroHoras(LocalDate data, LocalTime horarioEntrada, LocalTime horarioSaida) {

        if (data == null || horarioEntrada == null || horarioSaida == null) {
            throw new HorarioInvalidoException("A data e os horários devem ser informados.");
        }

        if (data.getYear() <= 0) {
            throw new HorarioInvalidoException("O ano da jornada deve ser maior que zero.");
        }

        if (!horarioSaida.isAfter(horarioEntrada)) {
            throw new HorarioInvalidoException("O horário de saída deve ser posterior ao de entrada.");
        }

        if (horarioEntrada.isBefore(ENTRADA_MINIMA)) {
            throw new HorarioInvalidoException("O horário de entrada não pode ser anterior às 06:00.");
        }

        if (horarioSaida.isAfter(SAIDA_MAXIMA)) {
            throw new HorarioInvalidoException("O horário de saída não pode ser posterior às 22:00.");
        }

        if(Duration.between(horarioEntrada, horarioSaida).compareTo(INTERVALO_ALMOCO) < 0) {
            throw new HorarioInvalidoException("A jornada não pode ser inferior ao intervalo de almoço.");
        }

        this.data = data;
        this.horarioEntrada = horarioEntrada;
        this.horarioSaida = horarioSaida;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHorarioEntrada() {
        return horarioEntrada;
    }

    public LocalTime getHorarioSaida() {
        return horarioSaida;
    }

    public Duration calcularHorasTrabalhadas() {
        return Duration.between(horarioEntrada, horarioSaida).minus(INTERVALO_ALMOCO);
    }

    public Duration calcularHorasExtras() {

        Duration horasExtras = calcularHorasTrabalhadas().minus(JORNADA_PADRAO);

        if (horasExtras.isNegative()) {
            return Duration.ZERO;
        }

        return horasExtras;
    }
}
