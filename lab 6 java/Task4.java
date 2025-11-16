import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char choice;

        do {
            System.out.println("Choose a pattern to print:");
            System.out.println("1) Pattern i");
            System.out.println("2) Pattern ii");
            System.out.println("3) Pattern iii");
            System.out.println("4) Pattern iv");
            System.out.println("5) Pattern v");
            System.out.print("Enter your choice (1-5): ");
            int option = input.nextInt();

            System.out.print("Enter number of rows: ");
            int rows = input.nextInt();

            switch (option) {
                case 1: // Pattern i
                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= rows; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                case 2: // Pattern ii
                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                case 3: // Pattern iii
                    for (int i = rows; i >= 1; i--) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                case 4: // Pattern iv
                    for (int i = 1; i <= rows; i++) {
                        for (int space = 1; space <= rows - i; space++) {
                            System.out.print(" ");
                        }
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                case 5: // Pattern v
                    for (int i = 1; i <= rows; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print(i);
                        }
                        System.out.println();
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

            System.out.print("Do you want to print another pattern? (y/n): ");
            choice = input.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("Program terminated.");
        input.close();
    }
}
