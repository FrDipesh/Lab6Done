import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double fuelEfficiency = 0;
        double priceGasPerGal = 0;
        double currentGas = 0;
        double miles;
        double cp100;
        boolean validfuelEfficiency = false;
        boolean validGasPrice = false;
        boolean validCurrentGas = false;



        do {
            System.out.println("Enter current number of Gallons of Gasoline in Vehicle: ");
            if (scan.hasNextDouble()) {
                currentGas = scan.nextDouble();
                if (currentGas >= 0) {
                    validCurrentGas = true;
                }
            }
            else {
                System.out.println("You entered an invalid input. Try again: ");
                scan.nextLine();
            }
        } while (!validCurrentGas);


        do {
            System.out.println("What is your price of price of gas per gal $: ");
            if (scan.hasNextDouble()) {
                priceGasPerGal = scan.nextDouble();
                if (priceGasPerGal > 0) {
                    validGasPrice = true;
                }
            }
            else {
                System.out.println("You entered an invalid input. Try again: ");
                scan.nextLine();
            }
        } while (!validGasPrice);

        do {
            System.out.println("What os your fuel efficiency in MPG: ");
            if (scan.hasNextDouble()) {
                fuelEfficiency = scan.nextDouble();
                if (currentGas > 0) {
                    validfuelEfficiency = true;
                }
            }
            else {
                System.out.println("You entered an invalid input. Try again: ");
                scan.nextLine();
            }
        } while (!validfuelEfficiency);


        miles = 100/fuelEfficiency;
        cp100 = miles * priceGasPerGal;

        System.out.printf("Cost per 100 miles in $: %8s", + cp100);
    }
}
