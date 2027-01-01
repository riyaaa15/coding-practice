import java.util.*;

public class practice {

    // Q1: Average of 3 numbers
    static void q1() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println("Average: " + (a + b + c) / 3.0);
    }

    // Q2: Area of square
    static void q2() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter side:");
        double side = sc.nextDouble();
        System.out.println("Area: " + side * side);
    }

    // Q3: if conditions with &&
    static void q3() {
        int x = 200, y = 50, z = 100;

        if (x > y && y > z) {
            System.out.println("Hello");
        }

        if (z > y && z < x) {
            System.out.println("Java");
        }

        if ((y + 200) < x && (y + 150) < z)
            ;
        System.out.println("Hello Java");
    }

    // Q4: compound operators (+=, -=, /=) and int division
    static void q4() {
        int x, y, z;
        x = y = z = 2;
        x += y;
        y -= z;
        z /= (x + y);
        System.out.println(x + " " + y + " " + z);
    }

    // Q5: operator precedence
    static void q5() {
        int x = 10, y = 5;

        int exp1 = (y * (x / y + x / y));
        int exp2 = (y * x / y + y * x / y);

        System.out.println(exp1);
        System.out.println(exp2);
    }

    // Q6: Ternary operator (pass/fail)
    static void q6() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks:");
        int marks = sc.nextInt();
        String status = (marks >= 33) ? "PASS" : "FAIL";
        System.out.println(status);
    }

    // Q7: if-else-if (income tax)
    static void q7() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter income:");
        int income = sc.nextInt();
        int tax;

        if (income < 500000) {
            tax = 0;
        } else if (income < 1000000) {
            tax = (int) (income * 0.2);
        } else {
            tax = (int) (income * 0.3);
        }

        System.out.println("Your tax is: " + tax);
    }

    // Q8: switch statement
    static void q8() {
        int number = 3;
        switch (number) {
            case 1:
                System.out.println("samosa");
                break;
            case 2:
                System.out.println("burger");
                break;
            case 3:
                System.out.println("mango shake");
                break;
            default:
                System.out.println("We wake up");
        }
    }

    // Q9: Calculator using switch
    static void q9() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers and an operator:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        char operator = sc.next().charAt(0);

        switch (operator) {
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
                System.out.println(a / b);
                break;
            case '%':
                System.out.println(a % b);
                break;
            default:
                System.out.println("Wrong operator");
        }
    }

    // Q10: Leap year
    static void q10() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year:");
        int year = sc.nextInt();

        boolean x = (year % 4) == 0;
        boolean y = (year % 100) != 0;
        boolean z = ((year % 100 == 0) && (year % 400 == 0));

        if (x && (y || z)) {
            System.out.println(year + " is a leap year");
        } else {
            System.out.println(year + " is not a leap year");
        }
    }

    // Q11: Sum of 1 to n (while loop)
    static void q11() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int sum = 0;
        int i = 1;

        while (i <= n) {
            sum += i;
            i++;
        }

        System.out.println("Sum is = " + sum);
    }

    // Q12: Reverse a number
    static void q12() {
        int n = 10899;
        int rev = 0;

        while (n > 0) {
            int lastDigit = n % 10;
            rev = (rev * 10) + lastDigit;
            n = n / 10;
        }

        System.out.println(rev);
    }

    // Q13: do-while with break, and continue in for loop
    static void q13() {
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("Enter your number:");
            int n = sc.nextInt();
            if (n % 10 == 0) {
                break;
            }
            System.out.println(n);
        } while (true);

        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println(i);
        }
    }

    // Q14: Check if a number is prime
    static void q14() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println(n + " is not prime");
            return;
        }

        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(n + " is prime");
        } else {
            System.out.println(n + " is not prime");
        }
    }

    // Q15: do-while (sum of even and odd numbers)
    static void q15() {
        Scanner sc = new Scanner(System.in);

        int number;
        int choice;
        int evenSum = 0;
        int oddSum = 0;

        do {
            System.out.println("enter the number");
            number = sc.nextInt();

            if (number % 2 == 0) {
                evenSum += number;
            } else {
                oddSum += number;
            }

            System.out.println("Do you want to continue? Press 1 for yes or 0 for no");

            choice = sc.nextInt();
        } while (choice == 1);

        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);
    }

    // Q16: Factorial of a number
    static void q16() {
        Scanner sc = new Scanner(System.in);
        long fact = 1;

        System.out.print("Enter any positive integer: ");
        int num = sc.nextInt();

        for (int i = 1; i <= num; i++) {
            fact *= i;
        }

        System.out.println("factorial of: " + num + " is " + fact);
    }

    // Q17: print star pattern
    static void q17() {
        for (int line = 1; line <= 4; line++) {
            for (int star = 1; star <= line; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Q18: inverted star pattern
    static void q18() {
        int n = 4;
        for (int line = 1; line <= n; line++) {
            for (int star = 1; star <= n - line + 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Q19: half-pyramid pattern
    static void q19() {
        int n = 4;

        for (int line = 1; line <= n; line++) {
            for (int num = 1; num <= line; num++) {
                System.out.print(num);
            }
            System.out.println();
        }

    }

    // Q20: CHARACTER pattern
    static void q20() {
        int n = 4;
        char ch = 'A';

        // outer loop
        for (int line = 1; line <= n; line++) {
            for (int chars = 1; chars <= line; chars++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }

    // Q21: Floyd's triangle
    static void q21() {
        int n = 5;
        int nums = 1;
        
        for(int line = 1; line <= n; line++) {
            for(int num = 1; num <= line; num++) {
                System.out.print(nums + " ");
                nums++;
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        // q1();
        q21();
    }
}
