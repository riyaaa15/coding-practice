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


    public static void main(String args[]) {
        // q1();
        q13();
    }
}
