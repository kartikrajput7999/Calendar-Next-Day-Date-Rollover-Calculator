
import java.util.Scanner;

public class Main {

    static boolean isLeapYear(int year) {
        return (year % 400 == 0) ||
               (year % 4 == 0 && year % 100 != 0);
    }

    static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                return 31;

            case 4: case 6: case 9: case 11:
                return 30;

            case 2:
                return isLeapYear(year) ? 29 : 28;

            default:
                return 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day month year: ");
        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int days = getDaysInMonth(month, year);

        if (day < 1 || day > days) {
            System.out.println("Invalid Date");
            return;
        }

        day++;

        if (day > days) {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf(
            "Next Date: %02d-%02d-%04d%n",
            day, month, year
        );

        sc.close();
    }
}
