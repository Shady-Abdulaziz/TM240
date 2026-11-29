/**
 * Page 7 – Stopping Condition (Escape Criterion)
 * Break out of the loop when |Z|^2 >= 4
 */
public class StoppingCondition {

    public static void main(String[] args) {
        double[][] testCases = {
                {0.2,  0.3},
                {0.6926468275607117, 0.3950846662673113}, // near boundary
                {0.035353256550645584, 0.45251936521675884},
                {0.08239841337155707, 0.6112638028437559},
                {0.9748420150215096, 0.16166255962398135},
                {0.3314195264284745, 0.5808362916780102},
                {0.9749700929027962, 0.01622309598464322},
                {0.6068613143774773, 0.5235741978205566},
                {0.9345529424830232, 0.8699626070760581}
        };

        System.out.println("=== Stopping Condition Demo (max 512 iterations) ===");
        for (double[] c : testCases) {
            int stoppedAt = iterCount(c[0], c[1]);
            System.out.printf("For C = %.4f + i%.4f  →  Stopped at: %d%n",
                    c[0], c[1], stoppedAt);
        }
    }

    /** Returns the iteration at which |Z|^2 >= 4, or 511 if never escapes. */
    public static int iterCount(double Cr, double Ci) {
        double Zr = 0, Zi = 0;
        double magSq;
        int i;
        for (i = 0; i < 512; i++) {
            double temp = Zr * Zr - Zi * Zi + Cr;
            Zi = 2 * Zr * Zi + Ci;
            Zr = temp;
            magSq = Zr * Zr + Zi * Zi;
            if (magSq >= 4) {
                break;   // escaped
            }
        }
        return (i - 1);   // matches the slide: "Stopped at (i-1)"
    }
}
