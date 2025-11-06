import java.util.Scanner;
public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int year = SafeInput.getRangedInt(in, "Enter your birth year", 1950, 2015);
        int month = SafeInput.getRangedInt(in, "Enter your birth month", 1, 12);
        int daysInMonth;
        switch (month) {
            case 2:
                daysInMonth = 28; // February
                break;
            case 4: case 6: case 9: case 11:
                daysInMonth = 30; // April, June, September, November
                break;
            default:
                daysInMonth = 31;
                break;
        }
        int day = SafeInput.getRangedInt(in, "Enter your birth day", 1, daysInMonth);

        int hour = SafeInput.getRangedInt(in, "Enter your birth hour (24-hour format)", 1, 24);
        int minute = SafeInput.getRangedInt(in, "Enter your birth minute", 1, 59);

        System.out.println("\nYou were born on " + month + "/" + day + "/" + year +
                " at " + hour + ":" + String.format("%02d", minute));
    }
}