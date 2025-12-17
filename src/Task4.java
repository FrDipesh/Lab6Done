import java.util.Random;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        int randomNum = rand.nextInt(10) +1;
        int userPick;

        do {
            System.out.print("Guess a number [1-10]: ");
            if (scan.hasNextInt()) {
                userPick = scan.nextInt();
                if (userPick >= 1 && userPick <= 10) break;
                else System.out.println("You must pick a number between 1 and 10: ");
            } else {
                System.out.println("Invalid input. Enter a whole number: ");
                scan.nextLine();
            }
        } while (true);

        System.out.println("Random number: " + randomNum);
        if (userPick == randomNum)
            System.out.println("You picked: " + userPick + " You guessed the number!");
        else if (userPick > randomNum)
            System.out.println("Too high!");
        else
            System.out.println("Too low!");

        scan.close();

    }
}
