import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        for (int i = 1; i <=100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(i + " can be divided by 3 and 5");
            } else if (i % 5 ==0) {
                System.out.println(i + " can be divided by 5");
            } else if  (i % 3 ==0) {
                System.out.println(i + " can be divided by 3");


            }
        }
        }
    }
