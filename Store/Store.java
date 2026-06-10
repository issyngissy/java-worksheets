import java.util.*;

public class Store {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("How many employee's would you like?");
        int employees = sc.nextInt();

        for (int i = 0; i < employees; i++) {
            System.out.println("Enter name for employee " + employees + ": ");
            String names = sc.nextLine();
            employees--;
        }
    }
}