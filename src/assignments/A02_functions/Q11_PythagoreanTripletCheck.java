//Write a function to check if a given triplet is a Pythagorean triplet or not.
// (A Pythagorean triplet is when the sum of the square of two numbers is equal to the square of the third number).

package assignments.A02_functions;

import java.util.Scanner;

public class Q11_PythagoreanTripletCheck {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        if(isPythagoreanTriplet(num1,num2,num3))
            System.out.println("Pythagorean Triplet");
        else
            System.out.println("Not a Pythagorean Triplet");
}

     static boolean isPythagoreanTriplet(int num1, int num2, int num3) {
        if(num1*num1 + num2*num2 == num3 * num3)
            return true;
        else
            return false;
     }
    }
