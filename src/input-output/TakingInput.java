import java.util.Scanner;

public class TakingInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        int n = scanner.nextInt();
        float f = scanner.nextFloat();

        System.out.println(s);
        System.out.println(n);
        System.out.println((int) Math.floor(f));

        scanner.close();
    }
}
