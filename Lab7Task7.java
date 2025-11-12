import java.util.Scanner;
public class Lab7Task7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input: ");
        String text = input.nextLine();
        int first = text.indexOf('f');
        int last = text.lastIndexOf('f');

        if (first == -1) {
        } else if (first == last) {
            System.out.println(first);
        } else {
            System.out.println(first + " " + last);
        }
	input.close();
    }
}
