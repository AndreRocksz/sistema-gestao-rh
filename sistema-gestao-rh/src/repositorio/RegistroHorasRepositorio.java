package repositorio;

import modelo.RegistroHoras;
import excecao.RegistroDuplicadoException;
import excecao.RegistroNaoEncontradoException;

import java.time.LocalDate;
import java.util.*;

public class RegistroHorasRepositorio {

    private final Map<Integer, Map<LocalDate, RegistroHoras>> registros = new HashMap<>();

    public void adicionar (int id, RegistroHoras registro) {

        Map<LocalDate, RegistroHoras> registrosFuncionarios = registros.computeIfAbsent(id, chave -> new HashMap<>());

        if (registrosFuncionarios.putIfAbsent(registro.getData(), registro) != null) {

            throw new RegistroDuplicadoException(
                    "Já existe um registro para essa data.");
        }
    }

    public boolean existe(int id, LocalDate data) {

        return registros.containsKey(id) && registros.get(id).containsKey(data);
    }

    public RegistroHoras buscarPorData(int id, LocalDate data) {

        if (!existe(id, data)) {
            throw new RegistroNaoEncontradoException("Nenhum registro encontrado para esta data.");
        }

        return registros.get(id).get(data);
    }

    public void alterar(int id, RegistroHoras registro) {

        if (!existe(id, registro.getData())) {
            throw new RegistroNaoEncontradoException("Não existe um registro para alterar");
        }

        registros.get(id).replace(registro.getData(), registro);
    }

    public List<RegistroHoras> listarPorFuncionario(int id) {

        if (!registros.containsKey(id)) {
            return List.of();
        }

        List<RegistroHoras> historico = new ArrayList<>(registros.get(id).values());

        historico.sort(Comparator.comparing(RegistroHoras::getData));

        return List.copyOf(historico);
    }
    public void removerPorFuncionario(int id) {
        registros.remove(id);
    }

}
