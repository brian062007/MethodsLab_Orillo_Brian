/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package brian;

/**
 *
 * @author Student
 */
public class MethodsLab {
    public static void greetUser() {
        System.out.println("hello lodi.");
       
    }

    // Task 2: Basic Arithmetic Methods
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero!");
            return 0;
        }
        return a / b;
    }

    // Task 3: Factorial Method
    public static long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Task 4: Array Summation Method
    public static int sumArray(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    // Task 5: Prime Number Checker
    public static boolean isPrime(int n) {
        if (n <= 1)
            return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    // MAIN PROGRAM
    public static void main(String[] args) {

        greetUser();

        // Hardcoded sample run values
        int num1 = 20;
        int num2 = 6;

        System.out.println("Using numbers: " + num1 + " and " + num2);

        // Task 2 Output
        System.out.println("\nArithmetic Results:");
        System.out.println("Addition: " + add(num1, num2));
        System.out.println("Subtraction: " + subtract(num1, num2));
        System.out.println("Multiplication: " + multiply(num1, num2));
        System.out.println("Division: " + divide(num1, num2));

        // Task 3: Factorial
        int factNum = 7;
        System.out.println("\nFactorial of " + factNum + " = " + factorial(factNum));

        // Task 4: Array Summation
        int[] numbers = { 5, 10, 15, 20, 25 };
        System.out.println("\nArray Sum = " + sumArray(numbers));

        // Task 5: Prime Checker
        int primeCheck = 21;
        System.out.println("\nChecking if " + primeCheck + " is prime...");
        if (isPrime(primeCheck)) {
            System.out.println(primeCheck + " is a prime number.");
        } else {
            System.out.println(primeCheck + " is NOT a prime number.");
        }
    }
}

