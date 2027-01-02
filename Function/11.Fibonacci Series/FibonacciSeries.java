import java.util.Scanner;
public class FibonacciSeries {
    public static void fib(int n) {
        if(n<=0){
            System.out.println("Value should be greater than zero");
            return;
        }
        int a = 0;
        int b = 1;
        if(n==1){
            System.out.println(a);
            return;
        }
        else {
            int i=2;
            System.out.print(a+" "+b+" ");
            while(i<n){
                int temp = b;
                b = a+b;
                a = temp;
                System.out.print(b+" ");
                i++;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        fib(n);
    }
}
