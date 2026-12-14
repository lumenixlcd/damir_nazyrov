import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] cities = {"Казань", "Москва", "Самара"};

        while (true) {
            System.out.println("1. Казань\n2. Москва\n3. Самара");
            System.out.print("Введите номер направления: ");
            try {
                int number = Integer.parseInt(scanner.nextLine());
                System.out.println("Направление: " + cities[number - 1]);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Введите номер от 1 до 3.");
            }
        }
        scanner.close();
    }
}
