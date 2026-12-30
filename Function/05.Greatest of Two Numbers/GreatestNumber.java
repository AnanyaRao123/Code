import java.util.Scanner;
public class GreatestNumber {
    public static int greatestNum(int a, int b){
        if (a>b){
            return a;
        }
        return b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Greatest of "+a+" and "+b+" is: "+greatestNum(a,b));
    }
}
