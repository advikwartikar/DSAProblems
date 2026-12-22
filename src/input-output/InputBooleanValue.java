import java.util.Scanner;

public class InputBooleanValue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean a = scanner.nextBoolean();

        System.out.println(a ? 1 : 0);

        scanner.close();
    }
}
