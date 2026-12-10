# Sistema de Gestão de RH — Controle de Jornada

Segundo projeto prático do curso de Back-end Java da EBAC. Aplicação de console para gerenciamento de funcionários e registros de jornada, com arquitetura em camadas e armazenamento em memória.

## Problema que o sistema resolve

O setor de Recursos Humanos precisa manter um cadastro confiável de funcionários e controlar as jornadas de diferentes cargos. Quando esse controle é feito sem validações, podem surgir registros duplicados, horários inconsistentes, horas extras acima dos limites estabelecidos e históricos associados a funcionários que já foram removidos. Além disso, buscar colaboradores apenas por matrícula dificulta o trabalho de quem administra muitos cadastros.

O projeto simula um portal centralizado para o administrador do RH, que realiza todos os cadastros e registros de jornada. O sistema aplica as regras do desafio, protege registros existentes contra substituição indevida e permite consultar históricos individuais. Os funcionários cadastrados não interagem diretamente com o portal.

## Funcionalidades

- Cadastro, listagem, busca por ID ou nome (inclusive busca parcial sem distinção de maiúsculas/minúsculas) e remoção de funcionários.
- Identificadores inteiros sequenciais, gerados automaticamente e não reutilizados durante a execução.
- Cadastro de data de nascimento e cálculo dinâmico da idade; aviso não impeditivo para menores de 16 anos.
- Registro diário de entrada e saída e cálculo de horas trabalhadas e extras.
- Consulta do histórico em ordem cronológica.
- Detecção de registros duplicados e alteração somente mediante confirmação no menu.
- Preservação do registro anterior quando uma alteração é recusada ou inválida.
- Exclusão do funcionário e de seu histórico mediante confirmação.
- Tratamento de entradas inválidas e exceções de negócio sem encerrar o menu.

## Regras de negócio

| Cargo | Registra jornada? | Limite diário de horas extras |
| --- | --- | --- |
| Gerente | Não | Não aplicável |
| Coordenador | Sim | 5 h |
| Analista | Sim | 3 h |
| Assistente | Sim | 3 h |
| Estagiário | Não | Não aplicável |

- Jornada padrão: 8 horas trabalhadas, com 1 hora de almoço descontada automaticamente (9 horas de permanência).
- Entrada a partir das 06:00 e saída até as 22:00, inclusive.
- Saída obrigatoriamente posterior à entrada; intervalo entre elas de pelo menos 1 hora, para evitar duração negativa após o almoço.
- Horas extras calculadas acima das 8 horas efetivamente trabalhadas, nunca negativas.
- Apenas um registro por funcionário por data. Limites de horas extras são comparados com precisão de minutos.
- Dados mantidos exclusivamente em memória, conforme o enunciado acadêmico. Ao encerrar o programa, os dados são perdidos.

Exemplo: entrada às 08:00 e saída às 20:00 correspondem a 12 horas de permanência, 11 horas trabalhadas e 3 horas extras. Esse registro é permitido para analistas, assistentes e coordenadores.

## Conceitos aprendidos e aplicados

- Programação orientada a objetos: abstração, herança, encapsulamento, polimorfismo e sobrescrita de métodos.
- Interfaces: `RegistravelPonto` estabelece o contrato dos cargos que podem possuir registros de jornada.
- Imutabilidade: atributos privados e finais; alterações de jornada substituem o objeto completo após validação.
- Collections: `ArrayList` para funcionários e `HashMap` aninhado (`Map<Integer, Map<LocalDate, RegistroHoras>>`) para jornadas.
- Busca linear, ordenação com `Comparator`, expressões lambda e referências de métodos.
- API `java.time`: `LocalDate`, `LocalTime`, `Period`, `Duration` e `DateTimeFormatter` com validação estrita.
- Exceções personalizadas não verificadas (`RuntimeException`), multi-catch e try-with-resources.
- Injeção de dependências por construtor, separação de responsabilidades e arquitetura em camadas.
- Leitura de entradas com `Scanner.nextLine()` e conversão explícita de tipos.

## Estrutura do projeto

```text
src/
├── Main.java
├── apresentacao/   # Menu e exibição de dados
├── excecao/        # Exceções personalizadas
├── interfaces/     # Contrato RegistravelPonto
├── modelo/         # Funcionários e RegistroHoras
├── repositorio/    # Armazenamento em memória
├── servico/        # Operações e regras de negócio
└── util/           # Leitura e conversão de entradas
```

`Main` inicializa as dependências e o menu. O menu recebe os dados do administrador e delega as operações aos serviços. Os objetos de domínio representam funcionários e jornadas; os repositórios encapsulam as coleções. O mapa externo de jornadas usa o ID do funcionário como chave e o mapa interno usa a data, permitindo localizar um registro sem percorrer todo o histórico.

## Como executar

**Pré-requisitos:** JDK 21 ou superior (projeto desenvolvido com JDK 25), terminal ou IntelliJ IDEA. Não há dependências externas.

No IntelliJ IDEA, abra a pasta do projeto, configure um JDK e, caso necessário, marque `src` como *Sources Root*. Execute a classe `Main.java`.

Pelo Git Bash ou terminal Linux/macOS, na raiz do projeto:

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out Main
```

## Menu

```text
1 - Cadastrar funcionário
2 - Listar funcionários
3 - Buscar funcionário
4 - Remover funcionário
5 - Registrar jornada
6 - Consultar histórico de jornadas
0 - Encerrar aplicação
```

Datas devem ser informadas no formato `dd/MM/yyyy` e horários no formato `HH:mm`. As confirmações aceitam `S` ou `N`.

## Validação do projeto

Foram executados 19 cenários de teste por meio de entradas simuladas no console, utilizando OpenJDK 21. Todos passaram na versão revisada, incluindo cadastro dos cinco cargos, buscas, jornadas normais e fracionadas, limites de horas extras, bloqueio de cargos, duplicidade, alterações, histórico, entradas inválidas, remoção e encerramento.

A versão atual não inclui uma suíte de testes automatizados no repositório. A inclusão de testes unitários com JUnit é prevista para uma futura refatoração.

## Possíveis evoluções

- Persistência em banco de dados e abstração dos repositórios.
- API REST com Spring Boot.
- Testes automatizados com JUnit.
- Autenticação, autorização e trilha de auditoria.
- Exclusão lógica e preservação de históricos para contextos reais.

Este é um projeto educacional; as regras de jornada e exclusão seguem o escopo do exercício, não constituindo um sistema trabalhista de produção.
