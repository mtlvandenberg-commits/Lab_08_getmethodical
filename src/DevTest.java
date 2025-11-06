import java.util.Scanner;
public class DevTest {
    public static void main() {
        Scanner in = new Scanner(System.in);
        // Testing A
        System.out.println("Testing getNonZeroLenString method\n");
        String name = SafeInput.getNonZeroLenString(in, "Enter your name");
        System.out.println("You entered: " + name );

        String color = SafeInput.getNonZeroLenString(in, "Enter your favorite color");
        System.out.println("You entered: "  + color);

        // Testing Part B: getInt
        System.out.println("\nTesting getInt method\n");
        int number = SafeInput.getInt(in, "Enter an integer");
        System.out.println("You entered: " + number);
        // Testing C
        System.out.println("\nTesting getDouble method\n");
        double numberDouble = SafeInput.getDouble(in, "Enter a double");
        System.out.println("You entered: " + numberDouble);
        // Testing Part D: getRangedInt
        System.out.println("\nTesting getRangedInt method\n");
        int rangedInt = SafeInput.getRangedInt(in, "Enter an integer between 1 and 10", 1, 10);
        System.out.println("You entered: " + rangedInt);
        // Testing Part E: getRangedDouble
        System.out.println("\nTesting getRangedDouble method\n");
        double rangedDouble = SafeInput.getRangedDouble(in, "Enter a double between 1.0 and 10.0", 1.0, 10.0);
        System.out.println("You entered: " + rangedDouble);
        // Testing Part F: getYNConfirm
        System.out.println("\nTesting getYNConfirm method\n");
        boolean confirm = SafeInput.getYNConfirm(in, "Do you want to continue?");
        System.out.println("You entered: " + (confirm ? "Yes" : "No"));
        // Testing Part G: getRegExString
        System.out.println("\nTesting getRegExString method\n");
        String ssn = SafeInput.getRegExString(in, "Enter your SSN (XXX-XX-XXXX)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("You entered: " + ssn);
    }
}
