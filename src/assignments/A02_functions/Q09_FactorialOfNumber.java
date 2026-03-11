/*
Write a program to print the factorial of a number by defining a method named 'Factorial'.
Factorial of any number n is represented by n! and is equal to 1 * 2 * 3 * .... * (n-1) *n. E.g.-
4! = 1 * 2 * 3 * 4 = 24
3! = 3 * 2 * 1 = 6
2! = 2 * 1 = 2
Also,
1! = 1
0! = 1
 */
package assignments.A02_functions;

import java.util.Scanner;

public class Q09_FactorialOfNumber {

    static long Factorial(int num)
    {
        if(num < 0)
            throw new IllegalArgumentException("Negative number not allowed");

        long fact = 1;

        for(int i = 1; i <= num; i++)
        {
            fact *= i;
        }
        return fact;
    }
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        while(!sc.hasNextInt())
        {
            System.out.println("Invalid Input. Please re-enter valid input.");
            sc.next();
        }

        int num = sc.nextInt();

//        if(num<0)
//            System.out.println("Invalid Input.");
//        else
            System.out.println("Factorial : " + Factorial(num));
    }
}
