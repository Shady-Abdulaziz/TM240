/**
 * Page 8 – Coloring based on Iteration Count
 * rgb[0] = (i & 0x07) << 5;
 * rgb[1] = ((i >> 3) & 0x07) << 5;
 * rgb[2] = ((i >> 6) & 0x07) << 5;
 */
public class ColorOutput {

    public static void main(String[] args) {
        double[][] testCases = {
                {0.6926468275607117, 0.3950846662673113},
                {0.035353256550645584, 0.45251936521675884},
                {0.08239841337155707, 0.6112638028437559},
                {0.9748420150215096, 0.16166255962398135},
                {0.3314195264284745, 0.5808362916780102},
                {0.9749700929027962, 0.01622309598464322},
                {0.6068613143774773, 0.5235741978205566},
                {0.9345529424830232, 0.8699626070760581}
        };

        System.out.println("=== Color Output Demo ===");
        for (double[] c : testCases) {
            int i = StoppingCondition.iterCount(c[0], c[1]);
            int[] rgb = colorFromIteration(i);
            System.out.printf("For C = %.4f + i%.4f  Stopped at %d  [%d,%d,%d]%n",
                    c[0], c[1], i, rgb[0], rgb[1], rgb[2]);
        }
    }

    /** Maps iteration count → RGB using 3-bit chunks shifted to the MSBs. */
    public static int[] colorFromIteration(int i) {
        int[] rgb = new int[3];
        rgb[0] = (i & 0x07) << 5;             // lower 3 bits → red   (0..224 step 32)
        rgb[1] = ((i >> 3) & 0x07) << 5;      // next 3 bits  → green
        rgb[2] = ((i >> 6) & 0x07) << 5;      // next 3 bits  → blue
        return rgb;
    }
}
