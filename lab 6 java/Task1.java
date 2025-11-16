import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter total numbers:");
        int N = sc.nextInt();

        int max = Integer.MIN_VALUE;
        int index = -1;

        System.out.println("Enter " + N + " integers:");

        for (int i = 1; i <= N; i++) {
            int num = sc.nextInt();  
            if (num > max) {        
                max = num;
                index = i;
            }
        }

        System.out.println("Max of numbers = " + max);
        System.out.println("Index of max = " + index);

        sc.close();
    }
}
