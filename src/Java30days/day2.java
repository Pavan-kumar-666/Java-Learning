package Java30days;

import java.util.Scanner;

public class day2   {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== DAY 2 JAVA TASKS MENU ===");
        System.out.println("1. Multiplication Table");
        System.out.println("2. Sum of First N Natural Numbers");
        System.out.println("3. Factorial of a Number");
        System.out.println("4. Count Digits in a Number");
        System.out.println("5. Reverse a Number");
        System.out.println("6. Palindrome Number Check");
        System.out.println("7. Sum of Digits");
        System.out.println("8. Armstrong Number Check");
        System.out.println("9. Prime Number Check");
        System.out.println("10. Fibonacci Series");
        System.out.print("Select a logic (1-10): ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1: {
                System.out.print("Enter a number: ");
                int n = sc.nextInt();
                for (int i = 1; i <= 10; i++) {
                    System.out.println(n + " x " + i + " = " + (n * i));
                }
                break;
            }
            case 2: {
                System.out.print("Enter N: ");
                int n = sc.nextInt();
                int sum = 0;
                for (int i = 1; i <= n; i++) {
                    sum += i;
                }
                System.out.println("Sum: " + sum);
                break;
            }
            case 3: {
                System.out.print("Enter a non-negative integer: ");
                int n = sc.nextInt();
                if (n < 0) {
                    System.out.println("Factorial is not defined for negative numbers");
                } else {
                    long fact = 1;
                    for (int i = 1; i <= n; i++) {
                        fact *= i;
                    }
                    System.out.println("Factorial: " + fact);
                }
                break;
            }
            case 4: {
                System.out.print("Enter an integer: ");
                int n = Math.abs(sc.nextInt());
                int count = (n == 0) ? 1 : 0;
                while (n > 0) {
                    count++;
                    n /= 10;
                }
                System.out.println("Digit Count: " + count);
                break;
            }
            case 5: {
                System.out.print("Enter an integer: ");
                int n = sc.nextInt();
                int rev = 0;
                while (n != 0) {
                    int digit = n % 10;
                    rev = rev * 10 + digit;
                    n /= 10;
                }
                System.out.println("Reversed: " + rev);
                break;
            }
            case 6: {
                System.out.print("Enter an integer: ");
                int n = sc.nextInt();
                int original = n;
                int rev = 0;
                while (n > 0) {
                    rev = rev * 10 + (n % 10);
                    n /= 10;
                }
                if (original >= 0 && original == rev) {
                    System.out.println("Palindrome");
                } else {
                    System.out.println("Not a Palindrome");
                }
                break;
            }
            case 7: {
                System.out.print("Enter an integer: ");
                int n = Math.abs(sc.nextInt());
                int sum = 0;
                while (n > 0) {
                    sum += n % 10;
                    n /= 10;
                }
                System.out.println("Sum of Digits: " + sum);
                break;
            }
            case 8: {
                System.out.print("Enter a positive integer: ");
                int n = sc.nextInt();
                int original = n;
                int digits = String.valueOf(Math.abs(n)).length();
                int sum = 0;
                int temp = n;
                while (temp > 0) {
                    int d = temp % 10;
                    sum += (int) Math.pow(d, digits);
                    temp /= 10;
                }
                if (n >= 0 && sum == original) {
                    System.out.println("Armstrong Number");
                } else {
                    System.out.println("Not an Armstrong Number");
                }
                break;
            }
            case 9: {
                System.out.print("Enter an integer: ");
                int n = sc.nextInt();
                boolean isPrime = n > 1;
                for (int i = 2; i * i <= n; i++) {
                    if (n % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
                System.out.println(isPrime ? "Prime Number" : "Not a Prime Number");
                break;
            }
            case 10: {
                System.out.print("Enter number of terms: ");
                int n = sc.nextInt();
                int a = 0, b = 1;
                for (int i = 1; i <= n; i++) {
                    System.out.print(a + " ");
                    int next = a + b;
                    a = b;
                    b = next;
                }
                System.out.println();
                break;
            }
            default:
                System.out.println("Invalid choice. Please select between 1 and 10.");
        }

        sc.close();
    }
}