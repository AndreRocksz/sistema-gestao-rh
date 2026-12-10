package modelo;

import interfaces.RegistravelPonto;

import java.time.Duration;
import java.time.LocalDate;

public class Coordenador extends Funcionario implements RegistravelPonto {

    public Coordenador(int id, String nome, LocalDate dataNascimento) {
        super(id, nome, dataNascimento);

    }

    @Override
    public String getCargo() {
        return "Coordenador";
    }

    @Override
    public Duration getLimiteHorasExtras() {
        return Duration.ofHours(5);
    }
}
