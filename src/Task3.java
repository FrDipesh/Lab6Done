import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double sideOne = 0;
        double sideTwo = 0;
        boolean doneSideOne = false;
        boolean doneSideTwo = false;

        do {
            System.out.println("Enter the Length of Side 1: ");
            if (scan.hasNextDouble()) {
                sideOne = scan.nextDouble();
                if (sideOne >= 0) {
                    doneSideOne = true;
                }
            } else {
                System.out.println("You entered an invalid input. Try again: ");
                scan.nextLine();
            }

        } while (!doneSideOne);

        do {
            System.out.println("Enter the Length of Side 2: ");
            if (scan.hasNextDouble()) {
                sideTwo = scan.nextDouble();
                if (sideTwo >= 0) {
                    doneSideTwo = true;
                }
            } else {
                System.out.println("You entered an invalid input. Try again: ");
                scan.nextLine();
            }
        } while (!doneSideTwo);

        double area = sideOne * sideTwo;
        double diagonal = Math.sqrt(Math.pow(sideOne, 2) + Math.pow(sideTwo, 2));
        double Perimeter = 2 * (sideOne + sideTwo);
        System.out.printf("%-15s%2s", "Side 1: ", + sideOne);
        System.out.printf("\n%-15s%2s", "Side 2: ", + sideTwo);
        System.out.printf("\n%-15s%2s", "Area: ", + area);
        System.out.printf("\n%-15s%2s", "Perimeter: ", + Perimeter);
        System.out.printf("\n%-15s%1f", "Diagonal: ", + diagonal);

    }
}
