import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Matcher m = Pattern.compile("[^ \\t]+").matcher(s);
        int count = 0;
        while (m.find()) {
            count++;
        }
        System.out.println(count);
    }
}
