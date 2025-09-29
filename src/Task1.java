import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double celIntoFahrenheit = 0;
        double celsius;
        boolean validCel = false;

        do {
            System.out.println("Enter your temperature in degree C to be converted to degrees F: ");
            if (scan.hasNextDouble()) {
                celsius = scan.nextInt();
                celIntoFahrenheit = (double) (celsius * 9 / 5) + 32;
                scan.nextLine();
                validCel = false;
            }
            else {
                System.out.println("You entered an invalid input. Try again: ");
                scan.nextLine();
            }
        } while (!validCel);

        System.out.println("Your degrees C into degrees F is: " + celIntoFahrenheit);


    }
}
