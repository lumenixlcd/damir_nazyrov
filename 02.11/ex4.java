import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Matcher m = Pattern.compile("[0-9]+").matcher(s);
        boolean found = false;
        while (m.find()) {
            System.out.println(m.group());
            found = true;
        }
        if (!found) {
            System.out.println("NONE");
        }
    }
}
