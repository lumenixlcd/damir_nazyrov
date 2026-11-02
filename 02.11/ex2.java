import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(s.matches("[a-z][a-z0-9_]{2,11}") ? "YES" : "NO");
    }
}
