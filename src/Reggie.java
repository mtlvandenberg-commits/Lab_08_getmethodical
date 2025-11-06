import java.util.Scanner;
public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String ssn = SafeInput.getRegExString(in,
                "Enter SSN (XXX-XX-XXXX)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN OK: " + ssn);

        String mNumber = SafeInput.getRegExString(in,
                "Enter UC M number (M#####)", "^(M|m)\\d{5}$");
        System.out.println("M-number OK: " + mNumber);

        String menu = SafeInput.getRegExString(in,
                "Choose one [O,S,V,Q]", "^[OoSsVvQq]$");
        System.out.println("Menu choice OK: " + menu);
    }
}