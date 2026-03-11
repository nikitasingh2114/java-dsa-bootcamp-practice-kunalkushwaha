//Write a function to find if a number is a palindrome or not. Take number as parameter.

package assignments.A02_functions;

import java.util.Scanner;

public class Q10_PalindromeNumberCheck {

    static boolean isPalindrome(int num)
    {
        int original = num;
        int reverse = 0;
        if(num<0)
            return false;

        while(num != 0)
        {
            int remainder = num % 10;
            reverse = reverse * 10 + remainder;
            num = num / 10;
        }

        return reverse == original;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if(isPalindrome(num))
            System.out.println("Palindrome Number");
        else
            System.out.println("Not a Palindrome Number");
    }
}
