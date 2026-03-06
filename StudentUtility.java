package ICE_Activity2_St10470141;

public class StudentUtility {

    // Method 1: Calculate Average
    public static double CalculateAverage(double num1, double num2, double num3, double num4) {
        double average = (num1 + num2 + num3 + num4) / 4;
        return average;
    }

    // Method 2: Convert Minutes to Seconds
    public static int ConvertMinutesToSeconds(int minutes) {
        int seconds = minutes * 60;
        return seconds;
    }

    // Method 3: Get Full Name
    public static String GetFullName(String firstName, String surname) {
        String fullName = firstName + " " + surname;
        return fullName;
    }

    // Method 4: Check Multiple of Five
    public static boolean isMultipleOfFive(int number) {
        return number % 5 == 0;
    }
}
