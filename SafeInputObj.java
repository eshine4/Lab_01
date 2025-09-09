import java.util.Scanner;

/**
 * Instance wrapper around SafeInput static methods.
 * Copy the same logic from SafeInput but make methods non-static and use this.pipe.
 */
public class SafeInputObj {
    private final Scanner pipe;

    public SafeInputObj() { this.pipe = new Scanner(System.in); }
    public SafeInputObj(Scanner scanner) { this.pipe = scanner == null ? new Scanner(System.in) : scanner; }

    public String getNonZeroLenString(String prompt) {
        String ret;
        do {
            System.out.print("\n" + prompt + ": ");
            ret = pipe.nextLine();
        } while (ret == null || ret.trim().length() == 0);
        return ret.trim();
    }

    public int getRangedInt(String prompt, int low, int high) {
        int retVal = 0; String trash; boolean done = false;
        do {
            System.out.print("\n" + prompt + "[" + low + "-" + high + "]: ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine();
                if (retVal >= low && retVal <= high) done = true;
                else System.out.println("Number out of range: " + retVal);
            } else {
                trash = pipe.nextLine();
                System.out.println("You must enter an int: " + trash);
            }
        } while (!done);
        return retVal;
    }

    public int getInt(String prompt) {
        int retVal = 0; String trash; boolean done = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) { retVal = pipe.nextInt(); pipe.nextLine(); done=true; }
            else { trash = pipe.nextLine(); System.out.println("You must enter an int: " + trash); }
        } while (!done);
        return retVal;
    }

    public double getDouble(String prompt) {
        double retVal = 0; String trash; boolean done = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) { retVal = pipe.nextDouble(); pipe.nextLine(); done=true; }
            else { trash = pipe.nextLine(); System.out.println("You must enter a double: " + trash); }
        } while (!done);
        return retVal;
    }

    public boolean getYNConfirm(String prompt) {
        boolean retVal = true; String response; boolean got=false;
        do {
            System.out.print("\n" + prompt + " [Y/N] ");
            response = pipe.nextLine();
            if (response.equalsIgnoreCase("Y")) { got=true; retVal=true; }
            else if (response.equalsIgnoreCase("N")) { got=true; retVal=false; }
            else System.out.println("You must answer [Y/N]! " + response);
        } while (!got);
        return retVal;
    }

    public String getRegExString(String prompt, String regExPattern) {
        String response; boolean got=false;
        do {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();
            if (response.matches(regExPattern)) got=true;
            else { System.out.println("\n" + response + " must match pattern " + regExPattern); System.out.println("Try again!"); }
        } while (!got);
        return response;
    }
}
