package servico;

import modelo.Funcionario;
import modelo.RegistroHoras;
import interfaces.RegistravelPonto;
import repositorio.FuncionarioRepositorio;
import repositorio.RegistroHorasRepositorio;
import excecao.RegistroNaoPermitidoException;
import excecao.LimiteHorasExtrasException;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class RegistroHorasServico {

    private final FuncionarioRepositorio funcionarioRepositorio;
    private final RegistroHorasRepositorio registroRepositorio;

    public RegistroHorasServico(
            FuncionarioRepositorio funcionarioRepositorio,
            RegistroHorasRepositorio registroRepositorio) {

        this.funcionarioRepositorio = funcionarioRepositorio;
        this.registroRepositorio = registroRepositorio;
    }

    public void registrar(int id, LocalDate data, LocalTime entrada, LocalTime saida) {

        RegistravelPonto registravel = validarFuncionario(id);

        RegistroHoras registro = new RegistroHoras(data, entrada, saida);

        validarHorasExtras(registravel, registro);

        registroRepositorio.adicionar(id, registro);
    }

    public void alterar(int id, LocalDate data, LocalTime entrada, LocalTime saida) {

        RegistravelPonto registravel = validarFuncionario(id);

        RegistroHoras novoRegistro = new RegistroHoras(data, entrada, saida);

        validarHorasExtras(registravel, novoRegistro);

        registroRepositorio.alterar(id, novoRegistro);
    }

    public boolean existeRegistro(int id, LocalDate data) {

        validarFuncionario(id);

        return registroRepositorio.existe(id, data);
    }

    public RegistroHoras buscarPorData(int id, LocalDate data) {

        funcionarioRepositorio.buscarPorId(id);

        return registroRepositorio.buscarPorData(id, data);
    }

    public List<RegistroHoras> listarPorFuncionario(int id) {

        funcionarioRepositorio.buscarPorId(id);

        return registroRepositorio.listarPorFuncionario(id);
    }

    private RegistravelPonto validarFuncionario(int id) {

        Funcionario funcionario = funcionarioRepositorio.buscarPorId(id);

        if (funcionario instanceof RegistravelPonto registravel) {
            return registravel;
        }

        throw new RegistroNaoPermitidoException("Funcionários do cargo " + funcionario.getCargo() + " não registram ponto.");

    }

    private void validarHorasExtras(RegistravelPonto registravel, RegistroHoras registro) {

        Duration horasExtras = registro.calcularHorasExtras();
        Duration limite = registravel.getLimiteHorasExtras();

        if (horasExtras.compareTo(limite) > 0) {
            throw new LimiteHorasExtrasException(
                    "O limite diário de " + limite.toHours()
                            + " horas extras foi ultrapassado.");
        }
    }
}
