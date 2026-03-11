//Define a program to find out whether a given number is even or odd.

package assignments.A02_functions;

import java.io.*;
import java.util.*;

public class Q02_EvenOrOddNumber {

    static void checkEvenOrOdd(int n)
    {
        if(n%2 == 0)
            System.out.println("Even Number");
        else
            System.out.println("Odd Number");
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        checkEvenOrOdd(num);

    }
}
