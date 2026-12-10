package servico;

import modelo.*;
import repositorio.FuncionarioRepositorio;
import repositorio.RegistroHorasRepositorio;
import excecao.DadosFuncionarioInvalidosException;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public class FuncionarioServico {

    private final FuncionarioRepositorio repositorio;
    private final RegistroHorasRepositorio registroRepositorio;

    private int proximoId = 1;

    public FuncionarioServico(
            FuncionarioRepositorio repositorio,
            RegistroHorasRepositorio registroRepositorio) {

        this.repositorio = repositorio;
        this.registroRepositorio = registroRepositorio;
    }

    public Funcionario cadastrar(String nome, LocalDate dataNascimento, String cargo) {

        if (cargo == null || cargo.isBlank()) {
            throw new DadosFuncionarioInvalidosException(
                    "O cargo deve ser informado.");
        }

        Funcionario funcionario = switch (cargo.strip().toLowerCase(Locale.ROOT)) {

            case "gerente" ->
                new Gerente(proximoId, nome, dataNascimento);

            case "estagiario", "estagiário" ->
                new Estagiario(proximoId, nome, dataNascimento);

            case "analista" ->
                new Analista(proximoId, nome, dataNascimento);

            case "assistente" ->
                new Assistente(proximoId, nome, dataNascimento);

            case "coordenador" ->
                new Coordenador(proximoId, nome, dataNascimento);

            default ->
                throw new DadosFuncionarioInvalidosException("Cargo inválido.");
        };

        repositorio.adicionar(funcionario);
        proximoId++;

        return funcionario;
    }

    public Funcionario buscarPorId(int id) {
        return repositorio.buscarPorId(id);
    }

    public List<Funcionario> buscarPorNome(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new DadosFuncionarioInvalidosException(
                    "Informe um nome para realizar a busca.");
        }

        return repositorio.buscarPorNome(nome);
    }

    public List<Funcionario> listarTodos() {
        return repositorio.listarTodos();
    }

    public void removerPorId(int id) {
        repositorio.removerPorId(id);
        registroRepositorio.removerPorFuncionario(id);
    }
}
