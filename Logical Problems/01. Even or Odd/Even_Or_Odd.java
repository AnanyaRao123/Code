import java.util.Scanner;
public class Even_Or_Odd {
    public static boolean isEven(int n) {
        if(n%2==0){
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
