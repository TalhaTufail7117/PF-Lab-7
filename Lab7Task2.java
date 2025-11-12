import java.util.Scanner;
public class Lab7Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== ASCII and Unicode Converter ===");
        System.out.println("1. Convert ASCII code to character");
        System.out.println("2. Convert character to Unicode");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = input.nextInt();

        if (choice == 1) {
            System.out.print("Enter an ASCII code (0 - 127): ");
            int code = input.nextInt();

            if (code < 0 || code > 127) {
                System.out.println("Error: ASCII code must be between 0 and 127.");
            } else {
                char character = (char) code;
                System.out.println("The character for ASCII code " + code + " is " + character);
            }
        } 
        else if (choice == 2) {
            System.out.print("Enter a character: ");
            char ch = input.next().charAt(0);
            int unicode = (int) ch;
            System.out.println("The Unicode for the character " + ch + " is " + unicode);
        } 
        else {
            System.out.println("Invalid choice. Please enter 1 or 2.");
        }
	input.close();
    }
}
