import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter 2 numbers");
        int a = input.nextInt();
        int b = input.nextInt();

        if (a > b) {
            System.out.println("A is greater than b");
        } else if (a == b) {
            System.out.println("Both numbers are equal");
        } else {
            System.out.println("B is greater than A");
        }
    }
}



