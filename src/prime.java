import java.util.Scanner;
public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean is_prime = true;
        if (n <= 1) {
            is_prime = false;
        } else if (n == 2) {
            is_prime = true;
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    is_prime = false;
                    break;
                }
            }
        }

        if (is_prime) {
            System.out.println("It is prime");
        } else {
            System.out.println("It is not prime");
        }
    }
}