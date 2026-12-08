package Java30days;

import java.util.Scanner;

public class day1 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("=== DAY 1 JAVA TASKS MENU ===");
            System.out.println("1. Formatted Output");
            System.out.println("2. Swap Without Temp");
            System.out.println("3. Temperature Converter");
            System.out.println("4. Interest Calculator");
            System.out.println("5. Bitwise Even/Odd");
            System.out.println("6. Largest of Three");
            System.out.println("7. Leap Year Validator");
            System.out.println("8. Character Classifier");
            System.out.println("9. Switch Calculator");
            System.out.println("10. Electricity Bill Slab");
            System.out.print("Select a logic (1-10): ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: {
                    System.out.print("Enter name, roll number, and GPA: ");
                    String name = sc.nextLine();
                    int roll = sc.nextInt();
                    double gpa = sc.nextDouble();
                    System.out.printf("%-15s %-10d %.2f%n", name, roll, gpa);
                    break;
                }
                case 2: {
                    System.out.print("Enter two integers: ");
                    int a = sc.nextInt();
                    int b = sc.nextInt();
                    a = a ^ b;
                    b = a ^ b;
                    a = a ^ b;
                    System.out.println("a = " + a + ", b = " + b);
                    break;
                }
                case 3: {
                    System.out.print("Enter temperature in Celsius: ");
                    double celsius = sc.nextDouble();
                    double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
                    double kelvin = celsius + 273.15;
                    System.out.printf("Fahrenheit: %.2f%nKelvin: %.2f%n", fahrenheit, kelvin);
                    break;
                }
                case 4: {
                    System.out.print("Enter principal, rate, and time: ");
                    double p = sc.nextDouble();
                    double r = sc.nextDouble();
                    double t = sc.nextDouble();
                    double si = (p * r * t) / 100.0;
                    double ci = p * Math.pow((1 + r / 100.0), t) - p;
                    System.out.printf("Simple Interest: %.2f%nCompound Interest: %.2f%n", si, ci);
                    break;
                }
                case 5: {
                    System.out.print("Enter an integer: ");
                    int n = sc.nextInt();
                    if ((n & 1) == 0) {
                        System.out.println("Even");
                    } else {
                        System.out.println("Odd");
                    }
                    break;
                }
                case 6: {
                    System.out.print("Enter three integers: ");
                    int a = sc.nextInt();
                    int b = sc.nextInt();
                    int c = sc.nextInt();
                    int max = (a > b) ? ((a > c) ? a : c) : ((b > c) ? b : c);
                    System.out.println("Largest: " + max);
                    break;
                }
                case 7: {
                    System.out.print("Enter a year: ");
                    int year = sc.nextInt();
                    boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                    System.out.println(isLeap ? "Leap Year" : "Not a Leap Year");
                    break;
                }
                case 8: {
                    System.out.print("Enter a single character: ");
                    char ch = sc.next().charAt(0);
                    if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                        System.out.println("Uppercase Vowel");
                    } else if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                        System.out.println("Lowercase Vowel");
                    } else if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                        System.out.println("Consonant");
                    } else if (ch >= '0' && ch <= '9') {
                        System.out.println("Digit");
                    } else {
                        System.out.println("Special Character");
                    }
                    break;
                }
                case 9: {
                    System.out.print("Enter expression (e.g., 10 + 5): ");
                    double a = sc.nextDouble();
                    char op = sc.next().charAt(0);
                    double b = sc.nextDouble();
                    switch (op) {
                        case '+':
                            System.out.println(a + b);
                            break;
                        case '-':
                            System.out.println(a - b);
                            break;
                        case '*':
                            System.out.println(a * b);
                            break;
                        case '/':
                            if (b != 0) {
                                System.out.println(a / b);
                            } else {
                                System.out.println("Cannot divide by zero");
                            }
                            break;
                        case '%':
                            if (b != 0) {
                                System.out.println(a % b);
                            } else {
                                System.out.println("Cannot modulo by zero");
                            }
                            break;
                        default:
                            System.out.println("Invalid operator");
                    }
                    break;
                }
                case 10: {
                    System.out.print("Enter electricity units: ");
                    int units = sc.nextInt();
                    double bill = 0;
                    if (units <= 100) {
                        bill = units * 2.0;
                    } else if (units <= 200) {
                        bill = (100 * 2.0) + ((units - 100) * 3.5);
                    } else {
                        bill = (100 * 2.0) + (100 * 3.5) + ((units - 200) * 5.0);
                    }
                    System.out.printf("Total Bill: %.2f%n", bill);
                    break;
                }
                default:
                    System.out.println("Invalid choice. Please select between 1 and 10.");
            }

            sc.close();
        }
    }

