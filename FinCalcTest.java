/** Plain Java tests with no external libraries. Compile both files, then run FinCalcTest. */
public class FinCalcTest {
    private static int failures = 0;

    private static void check(boolean condition, String name) {
        if (condition) {
            System.out.println("PASS  " + name);
        } else {
            System.out.println("FAIL  " + name);
            failures++;
        }
    }

    private static boolean throwsError(Runnable r) {
        try {
            r.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    public static void main(String[] args) {
        double emi = FinCalc.calculateEmi(500000, 9.5, 5);
        check(Math.abs(emi - 10500.93) < 0.01, "EMI known value");
        check(Math.abs(FinCalc.calculateEmi(120000, 0, 1) - 10000.0) < 1e-9, "EMI zero rate");
        check(throwsError(() -> FinCalc.calculateEmi(-1, 8, 5)), "EMI rejects bad input");

        double[] zero = FinCalc.calculateSip(1000, 0, 1);
        check(zero[1] == 12000 && zero[2] == 0, "SIP zero rate");
        double[] sip = FinCalc.calculateSip(5000, 12, 10);
        check(sip[0] == 600000 && sip[1] > sip[0], "SIP growth");
        check(Math.abs(sip[1] - 1161695.38) < 0.01, "SIP known value");
        check(throwsError(() -> FinCalc.calculateSip(0, 12, 10)), "SIP rejects bad input");

        System.out.println(failures == 0 ? "All tests passed" : failures + " test(s) failed");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
