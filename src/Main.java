import java.util.Scanner;

public class QuantityMeasurementApp {

    // METHOD TO VALIDATE INPUT
    public static boolean isNumeric(String input) {
        try {
            Double.parseDouble(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // METHOD TO COMPARE FEET VALUES
    public static boolean areEqual(double value1, double value2) {
        return value1 == value2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first value in feet: ");
        String input1 = sc.next();

        System.out.print("Enter second value in feet: ");
        String input2 = sc.next();

        // VALIDATION
        if (!isNumeric(input1) || !isNumeric(input2)) {
            System.out.println(" Invalid input. Please enter numeric values.");
            return;
        }

        double feet1 = Double.parseDouble(input1);
        double feet2 = Double.parseDouble(input2);

        // COMPARISON
        if (areEqual(feet1, feet2)) {
            System.out.println("Measurements are Equal");
        } else {
            System.out.println(" Measurements are Not Equal");
        }
    }
}