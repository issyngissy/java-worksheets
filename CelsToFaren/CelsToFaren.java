package CelsToFaren;
import java.util.*;

public class CelsToFaren {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cels;
        double faren;

        System.out.print("Enter your Degrees Celsius to be converted to Faren: ");
        cels = sc.nextInt();

        faren = 1.8 * cels + 32;

        System.out.println(cels + " Degrees Celsius is " + faren + " Farenheight");

        sc.close();
    }
        
}




