import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input number 1");
        int a = input.nextInt();
        System.out.println("Input number 2");
        int b = input.nextInt();
        System.out.println("Input number 3");
        int c = input.nextInt();
        boolean result = (a + b == c);
        System.out.println("Both numbers = 3rd number " + result);
    }
}