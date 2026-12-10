import apresentacao.Menu;
import repositorio.FuncionarioRepositorio;
import repositorio.RegistroHorasRepositorio;
import servico.FuncionarioServico;
import servico.RegistroHorasServico;
import util.LeitorEntrada;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        FuncionarioRepositorio funcionarioRepositorio = new FuncionarioRepositorio();

        RegistroHorasRepositorio registroRepositorio = new RegistroHorasRepositorio();

        FuncionarioServico funcionarioServico = new FuncionarioServico(funcionarioRepositorio, registroRepositorio);

        RegistroHorasServico registroServico = new RegistroHorasServico(funcionarioRepositorio, registroRepositorio);

        try (Scanner scanner = new Scanner(System.in)) {

            LeitorEntrada leitor = new LeitorEntrada(scanner);

            Menu menu = new Menu(funcionarioServico, registroServico, leitor);

            menu.executar();
        }
    }
}