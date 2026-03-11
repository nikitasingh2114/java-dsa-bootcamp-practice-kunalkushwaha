////Write a function that returns all prime numbers between two given numbers.
//
//package assignments.A02_functions;
//
//import java.util.Scanner;
//
//public class Q13_PrimeNumbersBetweenRange {
//
//    static boolean checkPrime(int num)
//    {
//        if(num < 2)
//            return false;
//
//        for(int i = 2; i*i <= num; i++)
//        {
//            if(num % i == 0)
//                return false;
//        }
//        return true;
//
//    }
//
//    public static void main(String[] args)
//    {
//        StringBuilder sb = new StringBuilder();
//        Scanner sc = new Scanner(System.in);
//
//        while(!sc.hasNextInt())
//        {
//            System.out.println("Invalid Input. Please re-enter a valid input. ");
//            sc.next();
//        }
//
//        int start = sc.nextInt();
//        int end = sc.nextInt();
//
//        if(start>end)
//        {
//            int temp = start;
//            start = end;
//            end = temp;
//        }
//
//        if(start<2)
//            start = 2;
//
//             for(int i = start; i <= end; i++)
//            {
//                if(checkPrime(i))
//                    sb.append(i).append(" ");
//            }
//            if(sb.length() == 0)
//                System.out.println("No primes");
//            else
//             System.out.print(sb);
//    }
//
//}



package assignments.A02_functions;

import java.util.Scanner;

public class Q12_PrimeNumbersBetweenRange {

    static boolean checkPrime(int num)
    {
        if(num < 2)
            return false;

        for(int i = 2; i * i <= num; i++)
        {
            if(num % i == 0)
                return false;
        }

        return true;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        while(!sc.hasNextInt())
        {
            System.out.println("Invalid Input. Enter a valid start value:");
            sc.next();
        }
        int start = sc.nextInt();

        while(!sc.hasNextInt())
        {
            System.out.println("Invalid Input. Enter a valid end value:");
            sc.next();
        }
        int end = sc.nextInt();

        if(start > end)
        {
            int temp = start;
            start = end;
            end = temp;
        }

        if(start < 2)
            start = 2;

        StringBuilder result = new StringBuilder();

        for(int i = start; i <= end; i++)
        {
            if(checkPrime(i))
                result.append(i).append(" ");
        }

        if(result.length() == 0)
            System.out.println("No primes");
        else
            System.out.println(result);

        sc.close();
    }
}