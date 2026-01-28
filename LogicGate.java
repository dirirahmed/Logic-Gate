import java.util.Scanner;

/**
 * Logic-Gate: A truth table generator for CSI 2101.
 * Demonstrates bitwise operations and boolean algebra.
 */
public class LogicGate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=====================================");
        System.out.println("   LOGIC-GATE: TRUTH TABLE GEN       ");
        System.out.println("=====================================");
        System.out.println("Select Logical Operation for (p, q, r):");
        System.out.println("1) (p ∧ q) ∨ r      [AND then OR]");
        System.out.println("2) (p ∨ q) → r      [OR then IMPLIES]");
        System.out.println("3) ¬(p ∧ q) ↔ r     [NAND then BICONDITIONAL]");
        System.out.print("\nChoice > ");
        
        int choice = scanner.nextInt();

        System.out.println("\n p | q | r | Result");
        System.out.println("-------------------");

        // Loop through all 8 combinations (2^3) using bit manipulation
        // i goes from 7 (111) down to 0 (000)
        for (int i = 7; i >= 0; i--) {
            boolean p = (i & 4) != 0; // Check 3rd bit
            boolean q = (i & 2) != 0; // Check 2nd bit
            boolean r = (i & 1) != 0; // Check 1st bit
            
            boolean result = false;

            switch (choice) {
                case 1:
                    result = (p && q) || r;
                    break;
                case 2:
                    // Material Implication: A -> B is !A || B
                    result = !(p || q) || r;
                    break;
                case 3:
                    // Biconditional: A <-> B is (A == B)
                    result = (!(p && q) == r);
                    break;
                default:
                    System.out.println("Invalid Choice.");
                    return;
            }

            // Print row formatted as 1s and 0s
            System.out.printf(" %d | %d | %d |   %d\n", 
                p ? 1 : 0, q ? 1 : 0, r ? 1 : 0, result ? 1 : 0);
        }
        System.out.println("-------------------");
    }
}