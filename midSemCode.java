import java.util.*;

public class midSemCode {

    public static double[] getTemperatures() {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many days of temperature data would you like to store? ");
        int days = sc.nextInt();
        double[] temps = new double[days];
        for (int i = 0; i < days; i++) {
            System.out.print("Enter temperature for day " + (i + 1) + ": ");
            temps[i] = sc.nextDouble();
        }
        return temps;
    }

    public static void displayAll(double[] temps) {
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < temps.length; i++) {
            System.out.println("Day " + (i + 1) + ": " + temps[i]);
        }
        System.out.println("--------------------------------------------------");
    }

    public static void displayMinMax(double[] temps) {
        double min = temps[0];
        double max = temps[0];
        for (int i = 1; i < temps.length; i++) {
            if (temps[i] < min) {
                min = temps[i];
            }
            if (temps[i] > max) {
                max = temps[i];
            }
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Minimum temperature: " + min);
        System.out.println("Maximum temperature: " + max);
        System.out.println("--------------------------------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] temps = getTemperatures();
        char userInput;
        do {
            System.out.println("--------------------------------------------------");
            System.out.print("Would you like to: " + "\n" + "a. Display all temperatures entered" + "\n" + "b. Display the highest and lowest temperature" + "\n" + "c. Exit the program: ");
            userInput = sc.next().charAt(0);
            if (userInput == 'a') {
                displayAll(temps);
            } else if (userInput == 'b') {
                displayMinMax(temps);
            } else if (userInput != 'c') {
                System.out.println("Invalid input");
            }
        } while (userInput != 'c');
    }
}
