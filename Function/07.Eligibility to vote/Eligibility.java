import java.util.Scanner;
import java.lang.Math;
public class Eligibility {
    public static String eligibleToVote(int age){
        if(age>18) {
            return "Eligible to vote"; 
        }
        return "Not eligible to vote";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        System.out.println("Age "+age+" is: "+eligibleToVote(age));
    }
}
