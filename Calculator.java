import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("CALCULATOR\n");
        System.out.print("1. ARITHMETIC\n");
        System.out.print("2. SCIENTIFIC CALCULATIONS\n");
        System.out.print("3. UNIT CONVERSION\n");
        System.out.print("ENTER YOUR CHOICE :");
        int ch = sc.nextInt();
        if (ch == 1) {
            System.out.print("ENTER THE TWO NUMBERS : ");
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.print("ENTER THE OPERATOR : ");
            char op = sc.next().charAt(0);
            if (op == '+') {
                System.out.print("THE ADDITION OF " + a + " AND " + b + " IS " + (a + b));
            } else if (op == '-') {
                System.out.print("THE SUBTRACTION OF " + a + " AND " + b + " IS " + (a - b));
            } else if (op == '*') {
                System.out.print("THE MULTIPLICATION OF " + a + " AND " + b + " IS " + (a * b));
            } else if (op == '/') {
                System.out.print("THE DIVISION OF " + a + " AND " + b + " IS " + (a / b));
            }
        }
        if (ch == 2) {
            System.out.println("\nSCIENTIFIC CALCULATIONS");
            System.out.println("1. Square Root");
            System.out.println("2. Power");
            System.out.print("Enter your choice: ");
            int sci = sc.nextInt();

            if (sci == 1) {
                System.out.print("Enter number: ");
                int n = sc.nextInt();
                System.out.println("Square Root = " + Math.sqrt(n));
            } else if (sci == 2) {
                System.out.print("Enter base: ");
                int base = sc.nextInt();
                System.out.print("Enter exponent: ");
                int exp = sc.nextInt();
                System.out.println("Power = " + Math.pow(base, exp));
            }
        }
        // ===== UNIT CONVERSIONS =====
        if (ch == 3) {
            System.out.println("\nUNIT CONVERSION");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. INR to USD");
            System.out.print("Enter your choice: ");
            int unit = sc.nextInt();

            if (unit == 1) {
                System.out.print("Enter Celsius: ");
                int c = sc.nextInt();
                System.out.println("Fahrenheit = " + ((c * 9 / 5) + 32));
            } else if (unit == 2) {
                System.out.print("Enter INR: ");
                int inr = sc.nextInt();
                System.out.println("USD = " + (inr / 83));
            }
        }
    }
    }

