import java.util.Scanner;
import java.lang.Math;
public class CalculatePower {
    public static double calculatePower(int base, int exponent) {
        double result = 1;
        for(int i=0;i<exponent;i++) {
            result *= base;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int exponent = sc.nextInt();
        System.out.println(base+" raised to the power of "+exponent+" is: "+calculatePower(base, exponent));
        System.out.println("Using buit-in method: "+base+" raised to the power of "+exponent+" is: "+Math.pow(base,exponent));
    }
}
