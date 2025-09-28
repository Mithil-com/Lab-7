import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number");
        double num1 = scanner.nextDouble();
        System.out.println("Enter 2nd number");
        double num2 = scanner.nextDouble();
        boolean result = (num1 < 1 && num1 > 0) && (num2 < 1 && num2 > 0);
        System.out.println("Both numbers between 0 and 1?: " + result);
    }
}
