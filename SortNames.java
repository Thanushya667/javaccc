import java.util.Scanner;
import java.util.Arrays;

public class SortNames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        // Number of names
        System.out.print("Enter number of names: ");
        n = sc.nextInt();
        sc.nextLine(); // consume newline

        String names[] = new String[n];

        // Input names
        System.out.println("Enter the names:");
        for(int i = 0; i < n; i++) {
            names[i] = sc.nextLine();
        }

        // Sort names alphabetically
        Arrays.sort(names);

        // Display sorted names
        System.out.println("Names in alphabetical order:");
        for(int i = 0; i < n; i++) {
            System.out.println(names[i]);
        }

        sc.close();
    }
}