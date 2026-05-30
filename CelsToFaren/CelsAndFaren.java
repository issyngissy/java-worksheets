import java.util.*;

public class CelsAndFaren {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double cels,faren;

        System.out.print("Would you like to convert from:" + "\n" + "(1). Celsius to Faren," + "\n" + "(2). or Faren to Celsius" + "\n" + "enter answer: ");
        choice = sc.nextInt();

        if(choice == 1) {

            System.out.print("Enter your Degrees Celsius to be converted to Faren: ");
            cels = sc.nextInt();

            faren = 1.8 * cels + 32;

            System.out.println(cels + " Degrees Celsius is " + faren + " Farenheight");
        } 
        else if(choice == 2) {

            System.out.print("Enter your Faren to be converted to Degrees Celsius: ");
            faren = sc.nextInt();

            cels = 0.555555 * (faren - 32);

            System.out.println(faren + " Fahrenheit is " + cels + " Degrees Celsius");
        }  
        sc.close();
    }
        
}




