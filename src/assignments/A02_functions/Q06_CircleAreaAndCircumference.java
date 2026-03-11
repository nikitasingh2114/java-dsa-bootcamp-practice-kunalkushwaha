//Write a program to print the circumference and area of a circle of radius entered by user
// by defining your own method.

package assignments.A02_functions;

import java.util.Scanner;

public class Q06_CircleAreaAndCircumference {

    static double calculateCircumference(double radius)
    {
        return 2 * Math.PI * radius;
    }

    static double calculateArea(double radius)
    {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        double radius;

        while (!sc.hasNextDouble()) {
            System.out.println("Invalid input. Enter a number:");
            sc.next();   // discard invalid token
        }

        radius = sc.nextDouble();

        if (radius < 0)
            System.out.println("Invalid radius");
        else {
            System.out.println("Circumference : " + calculateCircumference(radius));
            System.out.println("Area : " + calculateArea(radius));
        }
    }
}
