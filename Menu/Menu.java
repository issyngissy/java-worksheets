import java.util.*;

public class Menu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("What would you like to do?" +
            "\n" + "> 1. Sum of 2 Integers" +
            "\n" + "> 2. Product of 2 Integers" +
            "\n" + "> 3. Determine if 2 Integers are Divisible" +
            "\n" + "> 0. Exit");
        int choice = sc.nextInt();

        switch(choice) {
            case 1:
                Sum_of_two_ints();
                break;
            case 2:
                Prod_of_two_ints();
                break;
            case 3:
                Two_ints_are_divisible();
                break;
            case 4:
                //Exit();
                break;
        }
    }

    public static void Sum_of_two_ints() {
        Scanner sc = new Scanner(System.in);
        int answer;
        
        System.out.println("Enter number one");
        int numOne = sc.nextInt();

        System.out.println("Enter number two");
        int numTwo = sc.nextInt();

        answer = numOne + numTwo;

        System.out.println("Your answer is: " + answer);
    
    }

    private static void Prod_of_two_ints() {
        Scanner sc = new Scanner(System.in);
        int answer;
        
        System.out.println("Enter number one");
        int numOne = sc.nextInt();

        System.out.println("Enter number two");
        int numTwo = sc.nextInt();

        answer = numOne % numTwo;

        System.out.println("Your answer is: " + answer);
    }

    private static void Two_ints_are_divisible() {
        Scanner sc = new Scanner(System.in);
        int answer;
        
        System.out.println("Enter number one");
        int numOne = sc.nextInt();

        System.out.println("Enter number two");
        int numTwo = sc.nextInt();

        answer = numOne % numTwo;

        if(answer == 0) //

        System.out.println("Your answer is: " + answer);
    }

    
    
}
    

 