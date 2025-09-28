//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
int [] a1 = {1,2,3,4,5,6,7};
int [] a2 = {1,3,4,5,6,9,7};
if (a1.length >=2 && a2.length >= 2) {
    boolean output = (a1[0] == a2[0]) && (a1[a1.length -1] == a2[a2.length -1]);
    System.out.println(output);
}else {
    System.out.println("Array must be at least 2 long");
}
    }
}
