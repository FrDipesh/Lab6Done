import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double sideOne = 0;
        double sideTwo = 0;

        do {
            System.out.print("Enter the Length of Side 1: ");
            if (scan.hasNextDouble()) {
                sideOne = scan.nextDouble();
                if (sideOne > 0) break;
                else System.out.println("Side length must be > 0.");
            } else {
                System.out.println("You entered an invalid input. Try again:");
                scan.nextLine();
            }
        } while (true);

        do {
            System.out.print("Enter the Length of Side 2: ");
            if (scan.hasNextDouble()) {
                sideTwo = scan.nextDouble();
                if (sideTwo > 0) break;
                else System.out.println("Side length must be > 0.");
            } else {
                System.out.println("You entered an invalid input. Try again:");
                scan.nextLine();
            }
        } while (true);

        double area = sideOne * sideTwo;
        double diagonal = Math.sqrt(Math.pow(sideOne, 2) + Math.pow(sideTwo, 2));
        double perimeter = 2 * (sideOne + sideTwo);


        System.out.printf("\nArea: %.2f\n", area);
        System.out.printf("Perimeter: %.2f\n", perimeter);
        System.out.printf("Diagonal: %.2f\n", diagonal);

    }
}
