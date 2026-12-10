package modelo;

import interfaces.RegistravelPonto;

import java.time.Duration;
import java.time.LocalDate;

public class Assistente extends Funcionario implements RegistravelPonto {

    public Assistente(int id, String nome, LocalDate dataNascimento) {
        super(id, nome, dataNascimento);

    }

    @Override
    public String getCargo() {
        return "Assistente";
    }

    @Override
    public Duration getLimiteHorasExtras() {
        return Duration.ofHours(3);
    }
}
