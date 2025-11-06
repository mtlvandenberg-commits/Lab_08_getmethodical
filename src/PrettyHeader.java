import java.util.Scanner;

public class PrettyHeader {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String msg = SafeInput.getNonZeroLenString(in, "Enter the header message");
        SafeInput.prettyHeader(msg);
    }
}
