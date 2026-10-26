import java.util.Scanner;

public class zadanie2 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.println("Введите энергию: ");
		int energy = scan.nextInt();

		System.out.println("Введите количество домов: ");
		int n = scan.nextInt();

		int[] doma = new int[n];
		System.out.println("Введите расходы на дома через пробел: ");
		for (int i = 0; i < n; i++) {
			doma[i] = scan.nextInt();
		}

		System.out.println(lo(doma, energy));
		scan.close();
	}

	public static int lo(int[] doma, int energy) {
		int best = 0;
		int sum = 0;
		int left = 0;

		for (int right = 0; right < doma.length; right++) {
			sum += doma[right];
			while (sum > energy) {
				sum -= doma[left];
				left++;
			}
			best = Math.max(best, right - left + 1);
		}
		return best;
	}
}
