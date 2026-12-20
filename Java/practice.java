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

        if ((y + 200) < x && (y + 150) < z);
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

    public static void main(String args[]) {
        // q1();
        // q2();
        // q3();
        // q4();
        q5();
    }
}