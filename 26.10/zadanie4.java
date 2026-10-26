import java.util.Scanner;

public class zadanie4 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.println("Введите n: ");
		int n = scan.nextInt();

		System.out.println(ways(n, false));
		scan.close();
	}

	public static int ways(int n, boolean lastTwo) {
		if (n == 0) {
			return 1;
		}
		if (n < 0) {
			return 0;
		}
		int result = ways(n - 1, false);
		if (!lastTwo) {
			result += ways(n - 2, true);
		}
		return result;
	}
}
