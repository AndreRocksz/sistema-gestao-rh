package util;


import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class LeitorEntrada {

    private final Scanner scanner;

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter FORMATO_HORA =
            DateTimeFormatter.ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);

    public LeitorEntrada(Scanner scanner) {
        this.scanner = scanner;

    }

    public String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);

            String texto = scanner.nextLine().strip();

            if (!texto.isBlank()) {
                return texto;
            }

            System.out.println("O campo não pode estar vazio.");
        }
    }

    public int lerInteiro(String mensagem) {

        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    public LocalDate lerData(String mensagem) {

        while (true) {
            try {
               LocalDate data = LocalDate.parse(lerTexto(mensagem), FORMATO_DATA);

               if (data.getYear() <= 0) {
                   System.out.println("O ano deve ser maior do que zero.");
                   continue;
               }

               return data;

            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Utilize o formato dd/MM/yyyy.");
            }
        }
    }

    public LocalTime lerHorario(String mensagem) {

        while (true) {
            try {
                return LocalTime.parse(lerTexto(mensagem), FORMATO_HORA);

            } catch (DateTimeParseException e) {
                System.out.println("Horário inválido. Utilize o formato HH:mm.");

            }
        }
    }

    public boolean confirmar(String mensagem) {

        while (true) {
            String resposta = lerTexto(mensagem + " (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {
                return true;

            }

            if (resposta.equalsIgnoreCase("N")) {
                return false;

            }

            System.out.println("Digite S ou N.");
        }
    }
}
