import java.util.Scanner;

public class ExtractString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str;
        int start, length;

        // Input string
        System.out.print("Enter a string: ");
        str = sc.nextLine();

        // Input starting position
        System.out.print("Enter starting position: ");
        start = sc.nextInt();

        // Input length
        System.out.print("Enter length of substring: ");
        length = sc.nextInt();

        // Extract substring
        String extracted = str.substring(start, start + length);

        // Print result
        System.out.println("Extracted string: " + extracted);

        sc.close();
    }
}