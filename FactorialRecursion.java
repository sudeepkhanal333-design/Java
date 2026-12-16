import java.util.Scanner;

public class FactorialRecursion {
    public static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        scanner.close();
        
        long result = factorial(number);
        System.out.println("Factorial of " + number + " is: " + result);
    }
}
