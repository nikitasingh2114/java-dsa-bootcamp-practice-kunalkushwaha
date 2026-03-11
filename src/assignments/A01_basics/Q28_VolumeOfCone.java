//Volume Of Cone Java Program

package assignments.A01_basics;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Q28_VolumeOfCone {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        double radius = Double.parseDouble(br.readLine());
        double height = Double.parseDouble(br.readLine());

        double volume = (3.14*radius*radius*height)/3;

        System.out.println("The Volume of the Cone is : "+ volume);

    }
}