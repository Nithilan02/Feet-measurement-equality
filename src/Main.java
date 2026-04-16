public class QuantityMeasurementApp {

    // FEET CLASS
    static class Feet {
        private double value;

        public Feet(String input) {
            if (!isNumeric(input)) {
                throw new IllegalArgumentException("Invalid Feet value: " + input);
            }
            this.value = Double.parseDouble(input);
        }

        public boolean equals(Feet other) {
            return this.value == other.value;
        }
    }

    // INCHES CLASS
    static class Inches {
        private double value;

        public Inches(String input) {
            if (!isNumeric(input)) {
                throw new IllegalArgumentException("Invalid Inches value: " + input);
            }
            this.value = Double.parseDouble(input);
        }

        public boolean equals(Inches other) {
            return this.value == other.value;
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

    // STATIC METHOD FOR FEET CHECK
    public static boolean checkFeetEquality(String f1, String f2) {
        Feet feet1 = new Feet(f1);
        Feet feet2 = new Feet(f2);
        return feet1.equals(feet2);
    }

    // STATIC METHOD FOR INCHES CHECK
    public static boolean checkInchesEquality(String i1, String i2) {
        Inches in1 = new Inches(i1);
        Inches in2 = new Inches(i2);
        return in1.equals(in2);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        try {
            // HARDCODED VALUES
            String feet1 = "5";
            String feet2 = "5";

            String inch1 = "12";
            String inch2 = "12";

            boolean feetEqual = checkFeetEquality(feet1, feet2);
            boolean inchesEqual = checkInchesEquality(inch1, inch2);

            if (feetEqual && inchesEqual) {
                System.out.println("✅ Measurements are Equal");
            } else {
                System.out.println("❌ Measurements are Not Equal");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("❌ ERROR: " + e.getMessage());
        }
    }
}