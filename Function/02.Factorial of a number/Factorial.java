import java.util.Scanner;
public class Factorial {
    public static void factorial(int n){
        if(n<0){
            System.out.println("Invalid Number...");
            return;
        }
        int res = 1;
        for(int i=n;i>=1;i--){
            res *= i;
        }
        System.out.println("Factorial of "+n+" is "+res);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        factorial(n);
    }
}
