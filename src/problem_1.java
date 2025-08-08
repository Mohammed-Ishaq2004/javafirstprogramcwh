import java.util.Scanner;
public class problem_1 {
    public static void main(String[] args) {
        System.out.println("Take marks input:::");

        Scanner sc = new Scanner(System.in);

        System.out.println("Subject 1");
        int sub1 = sc.nextInt();
        System.out.println("Subject 2");
        int sub2 = sc.nextInt();
        System.out.println("Subject 3");
        int sub3 = sc.nextInt();
        System.out.println("Subject 4");
        int sub4 = sc.nextInt();
        System.out.println("Subject 5");
        int sub5 = sc.nextInt();
        float total_marks= sub1 + sub2 + sub3 + sub4 + sub5;
        int total=500;
        System.out.println("the percentage of student is::");
        System.out.println((total_marks/total)*100);


    }
}
