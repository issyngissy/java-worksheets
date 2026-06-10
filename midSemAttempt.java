import java.util.*;

public class midSemAttempt {

    public static double[] getTempuratures() {    // we use double[] because of
        Scanner sc = new Scanner(System.in);

        System.out.println("How many days would you like to do: ");
        int days = sc.nextInt();     //declare type for days and dont forget sc.nextInt()
            //how is days stored in an array
        double[] temps = new double[days];   // creating an object called "temps", made of an array of days
        for (int i = 0; i < days; i++) {
            System.out.println("Enter your input for day" + (i + 1) + ": ");
            temps[i] = sc.nextDouble();
            //stores input in temps array at current index
        }
        return temps;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("What would you like to do? " + "\n" + "a. See all tempuratures entered?");
        char choice = sc.next().charAt(0);

        if(choice == 'a') {
            getTempuratures();
        }
    }
}

