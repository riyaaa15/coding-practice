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

    public static void main(String args[]) {
        // q1();
        q2();
    }
}