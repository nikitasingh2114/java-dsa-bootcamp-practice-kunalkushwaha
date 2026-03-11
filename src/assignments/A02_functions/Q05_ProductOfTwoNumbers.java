//Define a method that returns the product of two numbers entered by user.

package assignments.A02_functions;

import java.util.Scanner;

public class Q05_ProductOfTwoNumbers {

    static double calculateProduct(double num1, double num2)
    {
        return num1 * num2;
    }

    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();

        System.out.println("Product: " + calculateProduct(num1, num2));
    }

}
