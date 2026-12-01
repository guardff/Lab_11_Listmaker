import java.util.Scanner;

public class SafeInput {

    /**
     * Gets a String from the user that has at least one character
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.trim().isEmpty());

        return retString;
    }

    /**
     * Gets an integer value from the user with no constraints
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return an unconstrained integer value
     */
    public static int getInt(Scanner pipe, String prompt) {
        int retValue = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retValue = pipe.nextInt();
                pipe.nextLine(); // Clear the newline buffer
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("You must enter a valid integer, not: " + trash);
            }
        } while (!done);

        return retValue;
    }

    /**
     * Gets a double value from the user with no constraints
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return an unconstrained double value
     */
    public static double getDouble(Scanner pipe, String prompt) {
        double retValue = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retValue = pipe.nextDouble();
                pipe.nextLine(); // Clear the newline buffer
                done = true;
            } else {
                trash = pipe.nextLine();
                System.out.println("You must enter a valid double, not: " + trash);
            }
        } while (!done);

        return retValue;
    }

    /**
     * Gets an integer value within a specified inclusive range
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param low    the lowest acceptable integer (inclusive)
     * @param high   the highest acceptable integer (inclusive)
     * @return an integer value within [low, high]
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retValue = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retValue = pipe.nextInt();
                pipe.nextLine(); // Clear the newline buffer
                if (retValue >= low && retValue <= high) {
                    done = true;
                } else {
                    System.out.println("Number is out of range [" + low + " - " + high + "]: " + retValue);
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("You must enter a valid integer, not: " + trash);
            }
        } while (!done);

        return retValue;
    }

    /**
     * Gets a double value within a specified inclusive range
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param low    the lowest acceptable double (inclusive)
     * @param high   the highest acceptable double (inclusive)
     * @return a double value within [low, high]
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retValue = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retValue = pipe.nextDouble();
                pipe.nextLine(); // Clear the newline buffer
                if (retValue >= low && retValue <= high) {
                    done = true;
                } else {
                    System.out.println("Number is out of range [" + low + " - " + high + "]: " + retValue);
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("You must enter a valid double, not: " + trash);
            }
        } while (!done);

        return retValue;
    }

    /**
     * Gets a Yes or No confirmation from the user [Y/N]
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return true for Yes (Y/y), false for No (N/n)
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean retVal = false;
        boolean done = false;

        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine().trim();
            if (response.equalsIgnoreCase("Y")) {
                retVal = true;
                done = true;
            } else if (response.equalsIgnoreCase("N")) {
                retVal = false;
                done = true;
            } else {
                System.out.println("You must answer [Y/N], not: " + response);
            }
        } while (!done);

        return retVal;
    }

    /**
     * Gets a String that matches a specific Regular Expression pattern
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @param regEx  the regular expression pattern the input must match
     * @return a String matching the regEx pattern
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String response = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();
            if (response.matches(regEx)) {
                done = true;
            } else {
                System.out.println("\"" + response + "\" does not match the required pattern.");
            }
        } while (!done);

        return response;
    }

    /**
     * Prints a centered header surrounded by asterisks
     *
     * @param msg the message to display inside the header
     */
    public static void prettyHeader(String msg) {
        final int TOTAL_WIDTH = 60;
        final int SIDE_STARS = 3;

        // Top border
        for (int i = 0; i < TOTAL_WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();

        // Middle row with centered message
        int availableSpace = TOTAL_WIDTH - (SIDE_STARS * 2);
        int paddingTotal = availableSpace - msg.length();
        int leftPadding = paddingTotal / 2;
        int rightPadding = paddingTotal - leftPadding;

        System.out.print("***");
        for (int i = 0; i < leftPadding; i++) {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < rightPadding; i++) {
            System.out.print(" ");
        }
        System.out.println("***");

        // Bottom border
        for (int i = 0; i < TOTAL_WIDTH; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
