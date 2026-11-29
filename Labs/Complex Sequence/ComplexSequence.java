/**
 * Page 6 – Preliminaries: Iterating with Complex Numbers
 * Implements Z(n+1) = Z(n)^2 + c  with Z0 = 0
 */
public class ComplexSequence {

    public static void main(String[] args) {
        double Zr = 0, Zi = 0;          // Z = 0 + 0i
        double Cr = 0.2, Ci = 0.3;      // c = 0.2 + 0.3i  (match the screenshot)

        System.out.println("=== Complex Sequence Z(n+1) = Z(n)^2 + c ===");
        System.out.printf("Initial: Z0 = %.2f + %.2fi%n%n", Zr, Zi);

        for (int i = 0; i < 10; i++) {
            // Step 1: compute real part of Zn+1 (must use OLD Zr, Zi)
            double temp = Zr * Zr - Zi * Zi + Cr;

            // Step 2: compute imaginary part of Zn+1 (uses OLD Zr, Zi)
            Zi = 2 * Zr * Zi + Ci;

            // Step 3: assign the new real part
            Zr = temp;

            System.out.printf("Z%d = %.15f + %.15fi%n", (i + 1), Zr, Zi);
        }
    }
}
