/* 
Bitwise AND Operator
Examples:

15  ->         1 1 1 1
            &  0 0 0 1
               -------
               0 0 0 1 , so this we can say it is an odd number.

44 ->          1 0 1 1 0 0
            &  0 0 0 0 0 1
               -----------
               0 0 0 0 0 0 , so this we can say it is an even number.
*/
import java.util.Scanner;
public class Even_Or_Odd {
    public static boolean isEven(int n) {
        if((n&1)==0){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(isEven(n));
        sc.close();
    }
}
