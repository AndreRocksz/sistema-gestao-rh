package apresentacao;

import excecao.*;
import modelo.Funcionario;
import modelo.RegistroHoras;
import servico.FuncionarioServico;
import servico.RegistroHorasServico;
import util.LeitorEntrada;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Menu {

    private final FuncionarioServico funcionarioServico;
    private final RegistroHorasServico registroServico;
    private final LeitorEntrada leitor;

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu");

    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    public Menu(FuncionarioServico funcionarioServico,
                RegistroHorasServico registroServico,
                LeitorEntrada leitor) {

        this.funcionarioServico = funcionarioServico;
        this.registroServico = registroServico;
        this.leitor = leitor;
    }

    public void executar() {

        System.out.println("Bem-vindo ao Portal de Recursos Humanos!");

        while (true) {

            exibirMenu();

            try {
                int opcao = leitor.lerInteiro("Selecione uma opção: ");

                switch  (opcao) {
                    case 1 -> cadastrarFuncionario();
                    case 2 -> listarFuncionarios();
                    case 3 -> buscarFuncionario();
                    case 4 -> removerFuncionario();
                    case 5 -> registrarJornada();
                    case 6 -> consultarHistorico();

                    case 0 -> {
                        System.out.println("Sistema encerrado. Até logo!");
                        return;
                    }

                    default -> System.out.println("Opção inválida.");
                }
            } catch (java.util.NoSuchElementException e) {
                System.out.println("Entrada encerrada. Sistema encerrado.");
                return;
            } catch (DadosFuncionarioInvalidosException |
                    FuncionarioNaoEncontradoException |
                    FuncionarioDuplicadoException |
                    HorarioInvalidoException |
                    LimiteHorasExtrasException |
                    RegistroNaoPermitidoException |
                    RegistroDuplicadoException |
                    RegistroNaoEncontradoException e) {

                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void exibirMenu() {

        System.out.println("""

                ========================================
                      PORTAL DE RECURSOS HUMANOS
                ========================================
                1 - Cadastrar funcionário
                2 - Listar funcionários
                3 - Buscar funcionário
                4 - Remover funcionário
                5 - Registrar jornada
                6 - Consultar histórico de jornadas
                0 - Encerrar aplicação
                ========================================
                """);
    }

    private void cadastrarFuncionario() {

        String nome = leitor.lerTexto("Nome completo: ");

        LocalDate nascimento = leitor.lerData("Data de nascimento (dd/MM/yyyy): ");

        System.out.println("""
                Selecione o cargo:
                1 - Gerente
                2 - Coordenador
                3 - Analista
                4 - Assistente
                5 - Estagiário
                """);

        int opcao = leitor.lerInteiro("Selecione o cargo: ");

        String cargo = switch (opcao) {
            case 1 -> "gerente";
            case 2 -> "coordenador";
            case 3 ->  "analista";
            case 4 -> "assistente";
            case 5 -> "estagiario";

            default -> throw new DadosFuncionarioInvalidosException("Cargo inválido.");

        };

        Funcionario funcionario = funcionarioServico.cadastrar(nome, nascimento, cargo);

        if (funcionario.calcularIdade() < 16) {
            System.out.println("ATENÇÃO: funcionário menor de 16 anos. Confirme a idade informada.");

        }

        System.out.println("Funcionário cadastrado com sucesso!");

        exibirFuncionario(funcionario);
    }

    private void listarFuncionarios() {

        List<Funcionario> funcionarios = funcionarioServico.listarTodos();

        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }

        for (Funcionario funcionario : funcionarios) {
            exibirFuncionario(funcionario);
        }
    }

    private void buscarFuncionario() {

        Funcionario funcionario = selecionarFuncionario();

        exibirFuncionario(funcionario);
    }

    private Funcionario selecionarFuncionario() {

        System.out.println("""
                Como deseja localizar o funcionário?
                1 - Por ID
                2 - Por nome
                """);

        int opcao = leitor.lerInteiro("Opção: ");

        if (opcao == 1) {
           int id = leitor.lerInteiro("ID do funcionário: ");
           return funcionarioServico.buscarPorId(id);

        }

        if (opcao == 2) {

            String nome = leitor.lerTexto("Nome do funcionário: ");

            List<Funcionario> resultados = funcionarioServico.buscarPorNome(nome);

            if (resultados.isEmpty()) {
                throw new FuncionarioNaoEncontradoException("Nenhum funcionário encontrado.");
            }

            if (resultados.size() == 1) {
                return resultados.get(0);
            }

            System.out.println("Funcionários encontrados: ");

            for  (Funcionario funcionario : resultados) {
                exibirFuncionario(funcionario);
            }

            int id = leitor.lerInteiro("Informe o ID do funcionário desejado: ");

            for (Funcionario funcionario : resultados) {
                if (funcionario.getId() == id) {
                    return funcionario;
                }
            }

            throw new FuncionarioNaoEncontradoException("O ID informado não pertence aos resultados de busca.");
        }

        throw new DadosFuncionarioInvalidosException("Opção de busca inválida");
    }

    private void removerFuncionario() {

        Funcionario funcionario = selecionarFuncionario();

        exibirFuncionario(funcionario);

        int quantidade = registroServico.listarPorFuncionario(funcionario.getId()).size();

        System.out.println("Registros que serão excluídos: " + quantidade);

        if (!leitor.confirmar("Confirma a exclusão definitiva?")) {
            System.out.println("Exclusão cancelada.");
            return;
        }

        funcionarioServico.removerPorId(funcionario.getId());

        System.out.println("Funcionário e histórico removidos com sucesso.");
    }

    private void registrarJornada() {

        Funcionario funcionario = selecionarFuncionario();

        int id = funcionario.getId();

        exibirFuncionario(funcionario);

        LocalDate data = leitor.lerData("Data da jornada (dd/MM/yyyy): ");

        boolean existente = registroServico.existeRegistro(id, data);

        if (existente) {

            System.out.println("Já existe um registro para essa data.");

            exibirRegistro(registroServico.buscarPorData(id, data));

            if (!leitor.confirmar("Deseja alterar o registro existente?")) {
                System.out.println("Registro original preservado.");
                return;
            }
        }

        LocalTime entrada = leitor.lerHorario("Horário de entrada (HH:mm): ");
        LocalTime saida = leitor.lerHorario("Horário de saída (HH:mm): ");

        if (existente) {
            registroServico.alterar(id, data, entrada, saida);
            System.out.println("Registro alterado com sucesso.");

        } else {
            registroServico.registrar(id, data, entrada , saida);
            System.out.println("Jornada registrada com sucesso.");
        }

        exibirRegistro(registroServico.buscarPorData(id, data));
    }

    private void consultarHistorico() {

        Funcionario funcionario = selecionarFuncionario();

        exibirFuncionario(funcionario);

        List<RegistroHoras> historico = registroServico.listarPorFuncionario(funcionario.getId());

        if (historico.isEmpty()) {
            System.out.println("Nenhuma jornada registrada.");
            return;
        }

        for (RegistroHoras registro : historico) {
            exibirRegistro(registro);
        }
    }

    private void exibirFuncionario(Funcionario funcionario) {

        System.out.println("----------------------------------------");
        System.out.println("ID: " + funcionario.getId());
        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("Cargo: " + funcionario.getCargo());
        System.out.println("Nascimento: " + funcionario.getDataNascimento().format(FORMATO_DATA));
        System.out.println("Idade: " + funcionario.calcularIdade() + " anos");
        System.out.println("----------------------------------------");
    }

    private void exibirRegistro(RegistroHoras registro) {

        System.out.println("----------------------------------------");
        System.out.println("Data: " + registro.getData().format(FORMATO_DATA));
        System.out.println("Entrada: " + registro.getHorarioEntrada().format(FORMATO_HORA));
        System.out.println("Saída: " + registro.getHorarioSaida().format(FORMATO_HORA));
        System.out.println("Horas trabalhadas: " + formatarDuracao(registro.calcularHorasTrabalhadas()));
        System.out.println("Horas extras: " + formatarDuracao(registro.calcularHorasExtras()));
        System.out.println("----------------------------------------");
    }

    private String formatarDuracao(Duration duracao) {

        return duracao.toHours() + "h " + duracao.toMinutesPart() + "min";

    }
}

