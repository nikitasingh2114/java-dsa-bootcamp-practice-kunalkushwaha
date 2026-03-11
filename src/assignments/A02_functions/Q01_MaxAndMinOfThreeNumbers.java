//Define two methods to print the maximum and the minimum number respectively among three
// numbers entered by the user.

package assignments.A02_functions;

import java.util.*;

public class Q01_MaxAndMinOfThreeNumbers {

    public static int maxFind(int a, int b, int c)
    {
        return Math.max(a,Math.max(b,c));
    }

    public static int minFind(int a, int b, int c)
    {

        return Math.min(a,Math.min(b,c));
    }

    public static void main(String[] args) throws Exception{

        Scanner sc = new Scanner(System.in);

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        //maxFind(num1,num2,num3);
        //minFind(num1,num2,num3);
        System.out.println("The maximum of three numbers is : "+maxFind(num1,num2,num3));
        System.out.println("The minimum of three numbers is : "+minFind(num1,num2,num3));


    }
}
