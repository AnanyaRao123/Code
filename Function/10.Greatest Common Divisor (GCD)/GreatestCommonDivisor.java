import java.util.Scanner;
public class GreatestCommonDivisor {
    public static int gcd(int a, int b) {
        while(b!=0){
            int temp = b;
            b = a%b;
            a = temp;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("GCD of "+num1+" and "+num2+" is: "+gcd(num1, num2));
    }
}
