import java.util.Scanner;
public class Function {
    public static int calculateSum(int a,int b){
        return a+b;
    }
    public static int calculateProduct(int a,int b){
        return a*b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Sum of "+a+" and "+b+" :"+calculateSum(a, b));
        System.out.println("Product of "+a+" and "+b+" :"+calculateProduct(a, b));
    }
}
