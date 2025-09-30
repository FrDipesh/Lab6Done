import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double celIntoFahrenheit = 0;
        double celsius = 0;
        boolean validCel = false;

        do {
            System.out.println("Enter your temperature in degree C to be converted to degrees F: ");
            if (scan.hasNextDouble()) {
                celsius = scan.nextInt();
                celIntoFahrenheit = (double) (celsius * 9 / 5) + 32;
                scan.nextLine();
                validCel = true;
            }
            else {
                System.out.println("You entered an invalid input. Try again: ");
                scan.nextLine();
            }
        } while (!validCel);

        System.out.printf("%-7s%-5s" , "Degrees F: " + celIntoFahrenheit);
        System.out.printf("\n%-7s%5s", "Degrees C: " + celsius);


    }
}
