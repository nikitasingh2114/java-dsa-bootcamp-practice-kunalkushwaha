//Write a program tto count the max occurrence of a digit in  1385757879;

package assignments.A01_basics;

import java.io.*;
import java.util.*;

public class Q67_DigitOccurrenceInNumber {

    public static void main(String[] args) throws Exception
    {
//      int num = 1385757879;
        int num = 100000;
        int originalNumber = num;

        int[] arr = new int[10];

        while(num!=0)
        {
            int r = num%10;
            arr[r]++;
            num = num/10;

        }

        int max = 0;
        int maxNumber = 0;
        for(int i=0;i<10;i++)
        {
            if(arr[i]>max)
            {
                max = arr[i];
                maxNumber = i;
            }
        }

        System.out.println("The maximum occurrence of "+maxNumber+" in "+originalNumber+" is "+max);
    }

}
