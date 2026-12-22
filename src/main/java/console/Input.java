package console;

import java.time.LocalDate;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Input {

    static private final DateTimeFormatter horaFormatter = DateTimeFormatter.ofPattern("H'h'mm");
    static private final DateTimeFormatter dataFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    static private Scanner teclado = new Scanner(System.in);

    static public String st(String mensagem) {

        while (true) {
            System.out.print(mensagem);
            String userInput = teclado.nextLine();
            if (userInput != null && !userInput.isBlank()) {
                return userInput;
            } else {
                System.out.println("\nEntrada Inválida: Caractéres não encontrados.");
            }

        }

    }

    static public int in(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String userInput = teclado.nextLine();
            if (userInput != null && !userInput.isBlank()) {
                try {

                    int userInputConverted = Integer.parseInt(userInput);

                    return userInputConverted;

                } catch (NumberFormatException e) {
                    System.out.println("\nEntrada Inválida: Digite somente números.");
                }
            } else {
                System.out.println("\nEntrada Inválida: Caractéres não encontrados.");
            }

        }

    }

    static public Double db(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String userInput = teclado.nextLine();
            if (userInput != null && !userInput.isBlank()) {
                try {

                    double userInputConverted = Double.parseDouble(userInput);

                    return userInputConverted;

                } catch (NumberFormatException e) {
                    System.out.println("\nEntrada Inválida: Digite somente números.");
                }
            } else {
                System.out.println("\nEntrada Inválida: Caractéres não encontrados.");
            }

        }

    }

    static public char ch(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String userInput = teclado.nextLine();
            if (userInput != null && !userInput.isBlank()) {
                return userInput.charAt(0);
            } else {
                System.out.println("\nEntrada Inválida: Caractér não encontrado.");
            }

        }

    }

    static public boolean yn(String mensagem) {
        while (true) {
            char c = Character.toLowerCase(ch(mensagem));
            if (c == 'y')
                return true;
            if (c == 'n')
                return false;
            System.out.println("Entrada Inválida: Nenhuma opção foi selecionada.");
        }
    }

    static public LocalDate ld(String mensagem) {

        

        while (true) {
            try {
                System.out.print(mensagem);
                String userInput = teclado.nextLine();
                userInput = userInput.replaceAll("^\\D+|\\D+$", "").replaceAll("\\D+", "/");
                return LocalDate.parse(userInput, dataFormatter);

            } catch (DateTimeParseException e) {
                System.out.println("\nData inválida. Tente novamente (Ex.: 30/12/2026; 30.12.2026; ou 30-12-2026).");
            }

        }

    }

    static public LocalTime lt(String mensagem) {

        

        while (true) {
            try {
                System.out.print(mensagem);
                String userInput = teclado.nextLine();
                userInput = userInput.replaceAll("^\\D+|\\D+$", "").replaceAll("\\D+", "h").trim();
                if (!userInput.isEmpty() && !userInput.contains("h")) {
                    userInput += "h00";
                }
                return LocalTime.parse(userInput, horaFormatter);

            } catch (DateTimeParseException e) {
                System.out.println("\nHorário inválido. Tente novamente (Ex.: 08:30 ou 8h30).");
            }

        }

    }
}
