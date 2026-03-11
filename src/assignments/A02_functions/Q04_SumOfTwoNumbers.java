//Write a program to print the sum of two numbers entered by user by defining your own method.

package assignments.A02_functions;

import java.util.Scanner;

public class Q04_SumOfTwoNumbers {

    static double calculateSum(double num1, double num2)
    {
        return num1+num2;
    }

    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();

        System.out.println("Sum: " + calculateSum(num1, num2));
    }

}
