

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a integer");
        int a = input.nextInt();
        int aa = a * 10 + a;
        int aaa = a * 100 + a * 10 + a;
        System.out.println(a);
        System.out.println(aa);
        System.out.println(aaa);
    }
}

