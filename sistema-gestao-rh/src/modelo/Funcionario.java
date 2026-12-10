package modelo;

import excecao.DadosFuncionarioInvalidosException;

import java.time.LocalDate;
import java.time.Period;

public abstract class Funcionario {

    private final int id;
    private final String nome;
    private final LocalDate dataNascimento;

    protected Funcionario(int id, String nome, LocalDate dataNascimento) {

        if (id <= 0) {
            throw new DadosFuncionarioInvalidosException(
                    "O ID deve ser maior do que zero.");
        }

        if (nome == null || nome.isBlank()) {
            throw new DadosFuncionarioInvalidosException(
                    "O nome não pode estar vazio.");
        }

        if (!nome.strip().matches("[\\p{L}\\p{M}]+(?:[ '’-]+[\\p{L}\\p{M}]+)*")) {
            throw new DadosFuncionarioInvalidosException(
                    "O nome contém caracteres inválidos.");
        }

        if (dataNascimento == null || dataNascimento.getYear() <= 0 || !dataNascimento.isBefore(LocalDate.now())) {
            throw new DadosFuncionarioInvalidosException(
                    "Data de nascimento inválida.");
        }

        this.id = id;
        this.nome = nome.strip();
        this.dataNascimento = dataNascimento;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public int calcularIdade() {
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    public abstract String getCargo();
}
