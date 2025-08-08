import java.util.Scanner;

public class takinginput_05 {
    public static void main(String[] args) {
        System.out.println("Taking Input From the user");
        Scanner sc = new Scanner(System.in);
        System.out.println("Number 1:");
      //  int a = sc.nextInt();
        float a = sc.nextFloat();
        System.out.println("Number 2:");
     //   int b = sc.nextInt();
        float b = sc.nextFloat();
      //  int sum = a + b;
        float sum = a + b;
        System.out.println("The sum is: ");
        System.out.println(sum);
    }
}

