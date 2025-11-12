import java.util.Scanner;
public class Lab7Task3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
	do {
            System.out.println("\n=== Decimal, Hex, and Binary Converter ===");
            System.out.println("1. Convert Decimal (0-15) to Hexadecimal");
            System.out.println("2. Convert Hexadecimal (0-F) to Binary");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1-3): ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a decimal value (0 to 15): ");
                    int decimal = input.nextInt();
		    if (decimal < 0 || decimal > 15) {
                        System.out.println(decimal + " is an invalid input");
                    } else {
                        String hex = Integer.toHexString(decimal).toUpperCase();
                        System.out.println("The hex value is " + hex);
                    }
                    break;
		case 2:
                    System.out.print("Enter a hex digit (0-F): ");
                    String hexInput = input.next().toUpperCase();
		    if (hexInput.length() != 1 || !("0123456789ABCDEF".contains(hexInput))) {
                        System.out.println(hexInput + " is an invalid input");
                    } else {
                        int decimalValue = Integer.parseInt(hexInput, 16);
                        String binary = Integer.toBinaryString(decimalValue);
                        System.out.println("The binary value is " + binary);
                    }
                    break;
		 case 3:
                    System.out.println("Exiting program. Goodbye!");
                    break;
	default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        } while (choice != 3);

        input.close();
    }
}
