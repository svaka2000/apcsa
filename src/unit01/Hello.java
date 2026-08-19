/**
 * Unit 1 — Using Objects and Methods
 *
 * A working demo of the Unit 1 gotchas. Run it, read the output,
 * and make sure every line matches what you predicted.
 *
 *   javac src/unit01/Hello.java && java -cp src/unit01 Hello
 */
public class Hello {

    public static void main(String[] args) {
        System.out.println("AP CSA — Unit 1");
        System.out.println();

        // Integer division truncates.
        System.out.println("7 / 2       = " + (7 / 2));        // 3, not 3.5
        System.out.println("7.0 / 2     = " + (7.0 / 2));      // 3.5

        // Casting truncates toward zero. It does not round.
        System.out.println("(int) 3.9   = " + (int) 3.9);      // 3
        System.out.println("(int) -3.9  = " + (int) -3.9);     // -3

        // int overflow wraps silently — no error.
        System.out.println("MAX + 1     = " + (Integer.MAX_VALUE + 1));

        // String methods. substring(a, b) excludes b.
        String s = "computer science";
        System.out.println("length      = " + s.length());
        System.out.println("substring   = " + s.substring(0, 8));
        System.out.println("indexOf     = " + s.indexOf("science"));

        // == compares references, .equals compares contents.
        String a = new String("hi");
        String b = new String("hi");
        System.out.println("a == b      = " + (a == b));        // false
        System.out.println("a.equals(b) = " + a.equals(b));     // true

        // Math class.
        System.out.println("Math.pow    = " + Math.pow(2, 10));
        System.out.println("Math.sqrt   = " + Math.sqrt(144));
        System.out.println("random 1-6  = " + rollDie());
    }

    /** Returns a random int in [1, 6]. The standard AP random-range formula. */
    public static int rollDie() {
        return (int) (Math.random() * 6) + 1;
    }
}
