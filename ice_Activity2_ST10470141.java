package com.mycompany.ice_activity2_ST10470141;

import ice_activity2_ST10470141.StudentUtility;
import java.util.Scanner;

public class ice_Activity2_ST10470141{

    public static void main(String[] args) {

        // 1. Calculate Average
        try (Scanner scanner = new Scanner(System.in)) {
            // 1. Calculate Average
            double avg = StudentUtility.CalculateAverage(75.5, 80.0, 68.5, 90.0);
            System.out.println("Average = " + avg);
            
            // 2. Convert Minutes to Seconds
            System.out.print("Enter minutes: ");
            int minutes = scanner.nextInt();
            
            int seconds = StudentUtility.ConvertMinutesToSeconds(minutes);
            System.out.println("Seconds = " + seconds);
            
            scanner.nextLine(); // clear buffer
            
            // 3. Get Full Name
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine();
            
            System.out.print("Enter surname: ");
            String surname = scanner.nextLine();
            
            String fullName = StudentUtility.GetFullName(firstName, surname);
            System.out.println("Full Name: " + fullName);
            
            // 4. Check Multiple of Five
            boolean result1 = StudentUtility.isMultipleOfFive(10);
            boolean result2 = StudentUtility.isMultipleOfFive(23);
            
            System.out.println("10 is multiple of 5: " + result1);
            System.out.println("23 is multiple of 5: " + result2);
        }
    }
}
