import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PROSTY KALKULATOR ===");

        System.out.print("Podaj pierwszą liczbę: ");
        double a = scanner.nextDouble();

        System.out.print("Podaj drugą liczbę: ");
        double b = scanner.nextDouble();

        System.out.println("Wybierz działanie:");
        System.out.println("1 - Dodawanie (+)");
        System.out.println("2 - Odejmowanie (-)");
        System.out.println("3 - Mnożenie (*)");
        System.out.println("4 - Dzielenie (/)");

        System.out.print("Twój wybór: ");
        int wybor = scanner.nextInt();

        double wynik;

        switch (wybor) {
            case 1:
                wynik = a + b;
                break;
            case 2:
                wynik = a - b;
                break;
            case 3:
                wynik = a * b;
                break;
            case 4:
                if (b == 0) {
                    System.out.println("Błąd: dzielenie przez zero!");
                    return;
                }
                wynik = a / b;
                break;
            default:
                System.out.println("Nieprawidłowy wybór!");
                return;
        }

        System.out.println("Wynik: " + wynik);
        scanner.close();
    }
}
