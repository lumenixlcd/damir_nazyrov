import java.util.Scanner;

public class zadanie3 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.println("Введите n: ");
		int n = scan.nextInt();

		System.out.println(minBatteries(n));
		scan.close();
	}

	public static int minBatteries(int n) {
		int[] batteries = {6, 4, 1};
		int[] dp = new int[n + 1];   // dp[0] = 0 по умолчанию

		for (int i = 1; i <= n; i++) {
			dp[i] = Integer.MAX_VALUE;
			for (int b : batteries) {
				if (i >= b && dp[i - b] + 1 < dp[i]) {
					dp[i] = dp[i - b] + 1;
				}
			}
		}
		return dp[n];
	}
}
