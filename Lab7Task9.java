import java.util.Scanner;
public class Lab7Task9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input: ");
        String text = input.nextLine();
        int first = text.indexOf('h');
        int last = text.lastIndexOf('h');

        if (first != -1 && last != -1 && first != last) {
            String middle = text.substring(first + 1, last);
            middle = middle.replace("h", "H");
            text = text.substring(0, first + 1) + middle + text.substring(last);
        }
        System.out.println("Correct Answer: " + text);
	input.close();
    }
}
