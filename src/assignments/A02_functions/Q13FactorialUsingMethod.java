//Write a function that returns the factorial of first n natural numbers.

package assignments.A02_functions;

import java.util.Scanner;

public class Q13FactorialUsingMethod {

    static long Factorial(int num)
    {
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

        int n = sc.nextInt();

        for(int i = 1; i <= n; i++)
        {
            System.out.print(Factorial(i)+ " ");
        }
    }


}
