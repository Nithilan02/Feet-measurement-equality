import java.util.*;

public class Main {

    // GENERIC QUANTITY CLASS
    static class Quantity {

        private double value;
        private String unit;

        // CONVERSION FACTORS TO FEET
        private static final Map<String, Double> conversionMap = new HashMap<>();

        static {
            conversionMap.put("feet", 1.0);
            conversionMap.put("inches", 1.0 / 12);
        }

        public Quantity(String value, String unit) {

            if (!isNumeric(value)) {
                throw new IllegalArgumentException("Invalid numeric value: " + value);
            }

            if (!conversionMap.containsKey(unit.toLowerCase())) {
                throw new IllegalArgumentException("Unsupported unit: " + unit);
            }

            this.value = Double.parseDouble(value);
            this.unit = unit.toLowerCase();
        }

        // CONVERT TO BASE UNIT (FEET)
        public double toFeet() {
            return value * conversionMap.get(unit);
        }

        // EQUALITY CHECK
        public boolean equals(Quantity other) {
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }
    }

    // COMMON VALIDATION
    public static boolean isNumeric(String input) {
        try {
            Double.parseDouble(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        try {
            // HARDCODED INPUTS
            Quantity q1 = new Quantity("5", "feet");
            Quantity q2 = new Quantity("60", "inches");

            if (q1.equals(q2)) {
                System.out.println("✅ Measurements are Equal");
            } else {
                System.out.println("❌ Measurements are Not Equal");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("❌ ERROR: " + e.getMessage());
        }
    }
}