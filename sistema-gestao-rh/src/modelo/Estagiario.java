package modelo;

import java.time.LocalDate;

public class Estagiario extends Funcionario {

    public Estagiario(int id, String nome, LocalDate dataNascimento) {
        super(id, nome, dataNascimento);

    }

    @Override
    public String getCargo() {
        return "Estagiário";
    }
}
