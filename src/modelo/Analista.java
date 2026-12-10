package modelo;

import interfaces.RegistravelPonto;

import java.time.Duration;
import java.time.LocalDate;

public class Analista extends Funcionario implements RegistravelPonto {

    public Analista(int id, String nome, LocalDate dataNascimento) {
        super(id, nome, dataNascimento);

    }

    @Override
    public String getCargo() {
        return "Analista";
    }

    @Override
    public Duration getLimiteHorasExtras() {
        return Duration.ofHours(3);
    }
}
