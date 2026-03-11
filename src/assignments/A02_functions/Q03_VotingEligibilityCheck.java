//A person is eligible to vote if his/her age is greater than or equal to 18.
// Define a method to find out if he/she is eligible to vote.

package assignments.A02_functions;

import java.util.Scanner;

public class Q03_VotingEligibilityCheck {

    static boolean isEligibleToVote(int age)
    {
        return age >= 18;
    }

    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();

        if(age < 0)
            System.out.println("Invalid age");
        else
            if(isEligibleToVote(age))
                System.out.println("Eligible to Vote");
            else
                System.out.println("Not eligible to Vote");

    }
}
