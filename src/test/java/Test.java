import java.util.Scanner;

public class Test {
    private static Scanner scanner;

	public static void main(String[] args) {
        scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();
        int sum = a + b;
        System.out.println("Sum: " + sum);
    }
}