import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Введите адрес: ");
            String address = scanner.nextLine();
            System.out.print("Введите вес: ");
            try {
                int weight = Integer.parseInt(scanner.nextLine());
                Parcel parcel = new Parcel(address, weight);
                System.out.println(parcel);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Вес должен быть целым числом.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.close();
    }
}
