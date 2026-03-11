//Define a method to find out if a number is prime or not.

package assignments.A02_functions;

import java.util.Scanner;
public class Q07_PrimeNumberCheck {

    static boolean checkPrime(int num)
    {
        int count = 0;
        for(int i = 1; i <= num; i++)
        {
            if(num % i == 0)
                count++;
        }
        if(count == 2)
            return true;
        return false;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        while(!sc.hasNextInt())
        {
            System.out.println("Invalid Input. Please re-enter a valid input. ");
            sc.next();
        }

        int num = sc.nextInt();

        if(num <= 1 || !checkPrime(num))
            System.out.println("Not a prime number");
        else
            System.out.println("Prime number");
    }

}
