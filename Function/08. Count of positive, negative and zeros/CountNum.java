import java.util.Scanner;
import java.lang.Math;
public class CountNum {
    public static void countNum() {
        Scanner sc = new Scanner(System.in);
        int pos = 0;
        int zero = 0;
        int neg = 0;
        String str;
        do {
            int num = sc.nextInt();
            if(num == 0) {
                zero++;
            }
            else if(num>0){
                pos++;
            }
            else {
                neg++;
            }
            System.out.println("Enter Y to continue");
            str = sc.next();
        }while(str.equalsIgnoreCase("Y"));
        System.out.println("Positive Numbers: "+pos);
        System.out.println("Negative Numbers: "+neg);
        System.out.println("Number of zeros: "+zero);
    }
    public static void main(String[] args) {
        countNum();
    }
}
