package repositorio;

import excecao.FuncionarioDuplicadoException;
import excecao.FuncionarioNaoEncontradoException;
import modelo.Funcionario;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FuncionarioRepositorio {

    private final List<Funcionario> funcionarios = new ArrayList<>();

    public void adicionar(Funcionario funcionario) {

        for (Funcionario cadastrado : funcionarios) {
            if (cadastrado.getId() == funcionario.getId()) {
                throw new FuncionarioDuplicadoException(
                        "Já existe um funcionário com esse ID.");
            }
        }

        funcionarios.add(funcionario);
    }

    public Funcionario buscarPorId(int id) {

        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getId() == id) {
                return funcionario;
            }
        }

        throw new FuncionarioNaoEncontradoException(
                "Funcionário não encontrado. ID: " + id);
    }

    public List<Funcionario> buscarPorNome(String nome) {

        List<Funcionario> resultados = new ArrayList<>();

        String termo = nome.strip().toLowerCase(Locale.ROOT);

        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getNome().toLowerCase(Locale.ROOT).contains(termo)) {

                resultados.add(funcionario);
            }
        }

        return List.copyOf(resultados);
    }

    public List<Funcionario> listarTodos() {
        return List.copyOf(funcionarios);
    }

    public void removerPorId(int id) {
        Funcionario funcionario = buscarPorId(id);
        funcionarios.remove(funcionario);
    }
}
