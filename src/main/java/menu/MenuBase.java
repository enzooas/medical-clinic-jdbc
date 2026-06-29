package menu;

import java.util.Scanner;

public abstract class MenuBase {

    protected final Scanner sc;

    protected MenuBase(Scanner sc) {
        this.sc = sc;
    }

    protected int readInt(String message) {

        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            try {
                int number = Integer.parseInt(value);

                if (number < 0) {
                    System.out.println("Digite um número maior ou igual a zero.");
                    continue;
                }
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    protected String readText(String message) {

        while (true) {
            System.out.print(message);
            String text = sc.nextLine().trim();

            if (!text.isBlank()) {
                return text;
            }
            System.out.println("O campo não pode ficar vazio.");
        }
    }

    protected void pause() {

        System.out.println("\nPressione ENTER para continuar...");
        sc.nextLine();
    }

    protected void printHeader(String title) {

        System.out.println();
        System.out.println("======================================");
        System.out.println(" " + title.toUpperCase());
        System.out.println("======================================");
    }
}