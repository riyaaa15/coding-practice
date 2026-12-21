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

    // Q6:
    static void q6() {
        Scanner sc = new Scanner(System.in);
        // int number = 4;

        // String type = ((number%2) == 0) ? "even" : "odd";
        // System.out.println(type);

        // int marks = sc.nextInt();
        // String Status = (marks >= 33) ? "PASS" : "FAIL";
        // System.out.println(Status);

        // int income = sc.nextInt();
        // int tax;

        // if(income < 500000) {
        // tax = 0;
        // } else if(income >= 500000 && income < 1000000){
        // tax = (int) (income * 0.2);
        // } else {
        // tax = (int) (income * 0.3);
        // }

        // System.out.println("you tax is: " + tax);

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

    public static void main(String args[]) {
        // q1();
        // q2();
        // q3();
        // q4();
        q6();
    }
}
