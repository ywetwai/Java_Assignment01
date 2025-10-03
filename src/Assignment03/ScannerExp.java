package Assignment03;
import java.util.Scanner;

public class ScannerExp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = scanner.nextInt();

        if (number > 0) {
            System.out.println("The number is positive " + number);
        } else if (number < 0) {
            System.out.println("The number is negative " + number);

        }else  {
            System.out.println("The number is zero");
        }
    }
}
