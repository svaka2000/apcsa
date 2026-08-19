/**
 * Unit 2 — Selection and Iteration
 *
 *   javac src/unit02/ControlFlow.java && java -cp src/unit02 ControlFlow
 */
public class ControlFlow {

    public static void main(String[] args) {
        System.out.println("Grades:");
        for (int score : new int[] {95, 83, 71, 64, 50}) {
            System.out.println("  " + score + " -> " + letterGrade(score));
        }

        System.out.println("\nFizzBuzz (1-15):");
        for (int i = 1; i <= 15; i++) {
            System.out.print(fizzBuzz(i) + " ");
        }
        System.out.println();

        // Nested loops: body runs 3 * 4 = 12 times.
        System.out.println("\nTimes table:");
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 4; col++) {
                System.out.print(row * col + "\t");
            }
            System.out.println();
        }

        // Triangular nested loop: 0 + 1 + 2 + 3 + 4 = 10 stars.
        System.out.println("\nTriangle:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Short-circuit && guarding a null check — order matters.
        String nothing = null;
        if (nothing != null && nothing.length() > 0) {
            System.out.println("never reached");
        } else {
            System.out.println("\nShort-circuit saved us from a NullPointerException.");
        }
    }

    /** Standard else-if ladder. Order matters: check highest first. */
    public static String letterGrade(int score) {
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public static String fizzBuzz(int n) {
        if (n % 15 == 0) {
            return "FizzBuzz";
        } else if (n % 3 == 0) {
            return "Fizz";
        } else if (n % 5 == 0) {
            return "Buzz";
        }
        return "" + n;
    }
}
