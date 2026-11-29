/**
 * Simple finance calculators: loan EMI and SIP returns.
 *
 * Usage:
 *   java FinCalc.java emi 500000 9.5 5
 *   java FinCalc.java sip 5000 12 10
 */
public class FinCalc {

    /** Monthly EMI: P * r * (1 + r)^n / ((1 + r)^n - 1). */
    public static double calculateEmi(double principal, double annualRate, double years) {
        if (principal <= 0 || years <= 0 || annualRate < 0) {
            throw new IllegalArgumentException(
                    "principal and years must be positive, rate cannot be negative");
        }
        int months = (int) Math.round(years * 12);
        double r = annualRate / 12 / 100;
        if (r == 0) {
            return principal / months;
        }
        double factor = Math.pow(1 + r, months);
        return principal * r * factor / (factor - 1);
    }

    /** SIP future value with the instalment paid at the start of each month. */
    public static double[] calculateSip(double monthlyAmount, double annualRate, double years) {
        if (monthlyAmount <= 0 || years <= 0 || annualRate < 0) {
            throw new IllegalArgumentException(
                    "amount and years must be positive, rate cannot be negative");
        }
        int months = (int) Math.round(years * 12);
        double i = annualRate / 12 / 100;
        double invested = monthlyAmount * months;
        double futureValue = (i == 0)
                ? invested
                : monthlyAmount * ((Math.pow(1 + i, months) - 1) / i) * (1 + i);
        return new double[] {invested, futureValue, futureValue - invested};
    }

    private static void usage() {
        System.out.println("Usage:");
        System.out.println("  java FinCalc.java emi <principal> <annualRate%> <years>");
        System.out.println("  java FinCalc.java sip <monthlyAmount> <annualRate%> <years>");
    }

    public static void main(String[] args) {
        if (args.length != 4) {
            usage();
            return;
        }
        try {
            double a = Double.parseDouble(args[1]);
            double rate = Double.parseDouble(args[2]);
            double years = Double.parseDouble(args[3]);

            if (args[0].equalsIgnoreCase("emi")) {
                double emi = calculateEmi(a, rate, years);
                double total = emi * Math.round(years * 12);
                System.out.printf("Monthly EMI    : %,.2f%n", emi);
                System.out.printf("Total payment  : %,.2f%n", total);
                System.out.printf("Total interest : %,.2f%n", total - a);
            } else if (args[0].equalsIgnoreCase("sip")) {
                double[] r = calculateSip(a, rate, years);
                System.out.printf("Amount invested : %,.2f%n", r[0]);
                System.out.printf("Future value    : %,.2f%n", r[1]);
                System.out.printf("Estimated gains : %,.2f%n", r[2]);
            } else {
                usage();
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: amount, rate and years must be numbers.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
