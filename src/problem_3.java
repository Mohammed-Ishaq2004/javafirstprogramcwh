//program converts kms to miles
import java.util.Scanner;
public class problem_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter distance in kilometer:");
        float km = sc.nextFloat();
        double miles = km*0.62;
        System.out.println("Distance in miles:");
        System.out.println(miles);

    }
}
