import java.util.Scanner;

public class Task5{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = input.nextInt();

        System.out.print("Enter first day of the year (0=Sun, 1=Mon, ..., 6=Sat): ");
        int startDay = input.nextInt();

        int daysInMonth = 0;
        int dayOfWeek = startDay;

        for (int month = 1; month <= 12; month++) {

            // Print month name using if-else (no arrays)
            System.out.println();
            if (month == 1) System.out.println("January " + year);
            else if (month == 2) System.out.println("February " + year);
            else if (month == 3) System.out.println("March " + year);
            else if (month == 4) System.out.println("April " + year);
            else if (month == 5) System.out.println("May " + year);
            else if (month == 6) System.out.println("June " + year);
            else if (month == 7) System.out.println("July " + year);
            else if (month == 8) System.out.println("August " + year);
            else if (month == 9) System.out.println("September " + year);
            else if (month == 10) System.out.println("October " + year);
            else if (month == 11) System.out.println("November " + year);
            else if (month == 12) System.out.println("December " + year);

            System.out.println("Sun Mon Tue Wed Thu Fri Sat");

            // Determine days in month
            if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12)
                daysInMonth = 31;
            else if (month == 4 || month == 6 || month == 9 || month == 11)
                daysInMonth = 30;
            else if (month == 2) {
                // Leap year check
                if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0))
                    daysInMonth = 29;
                else
                    daysInMonth = 28;
            }

            // Print initial spaces
            for (int space = 0; space < dayOfWeek; space++) {
                System.out.print("    ");
            }

            // Print days
            for (int day = 1; day <= daysInMonth; day++) {
                System.out.printf("%3d ", day);
                dayOfWeek++;
                if (dayOfWeek == 7) {
                    dayOfWeek = 0;
                    System.out.println();
                }
            }
            System.out.println();

            // Update start day for next month
        }

        input.close();
    }
}
