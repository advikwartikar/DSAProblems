import java.util.Scanner;

public class PrintWithSeparator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s1 = scanner.next();
        String s2 = scanner.next();
        String separator = scanner.next();

        System.out.println(s1 + separator + s2);

        scanner.close();
    }
}
