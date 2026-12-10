package modelo;

import java.time.LocalDate;

public class Gerente extends Funcionario {

    public Gerente(int id, String nome, LocalDate dataNascimento) {
        super(id, nome, dataNascimento);

    }

    @Override
    public String getCargo() {
        return "Gerente";
    }
}
