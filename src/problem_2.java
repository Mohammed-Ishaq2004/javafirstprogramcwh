//program to asks a name greet with hello < name>, have a good day

import java.util.Scanner;
public class problem_2 {
    public static void main(String[] args) {
        System.out.println("Enter his/her name:");
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        System.out.println("Hello " + "<"+str+"> ,have a good day");
    }

}
