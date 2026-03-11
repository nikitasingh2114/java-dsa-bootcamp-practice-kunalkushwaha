/*
Write a program that will ask the user to enter his/her marks (out of 100).
Define a method that will display grades according to the marks entered as below:
Marks        Grade
91-100         AA
81-90          AB
71-80          BB
61-70          BC
51-60          CD
41-50          DD
<=40          Fail
 */

package assignments.A02_functions;

import java.util.Scanner;

public class Q08_GradeCalculator {
    static String calculateGrade(double marks)
    {
        //String grade = null;
        if(marks >= 91 && marks <= 100)
            //grade = "AA";
            return "AA";
        else if(marks >= 81 && marks <= 90)
            //grade = "AB";
            return "AB";
        else if(marks >= 71 && marks <= 80)
           // grade = "BB";
            return "BB";
        else if(marks >= 61 && marks <= 70)
            //grade = "BC";
            return "BC";
        else if(marks >= 51 && marks <= 60)
            //grade = "CD";
            return "CD";
        else if(marks >= 41 && marks <= 50)
           // grade = "DD";
            return "DD";
        else
            //grade = "Fail";
            return "Fail";

        //return grade;

    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        while(!sc.hasNextDouble())
        {
            System.out.println("Invalid marks entered. Please enter Valid Marks again.");
            sc.next();
        }

        double marks = sc.nextDouble();

        if(marks < 0 || marks > 100)
            System.out.println("Invalid marks entered.");
        else
            System.out.println(calculateGrade(marks));
    }
}
