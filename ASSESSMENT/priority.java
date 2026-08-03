import java.util.PriorityQueue;
import java.util.Scanner;

public class priority {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        PriorityQueue<String> SR = new PriorityQueue<>();

        int ID ;
        String Name;
        int Severity;

        System.out.println("Enter ID: ");
        System.out.println("Enter System Name: ");
        System.out.println("Enter Severity: \n1.Critical\n2.High\n3.Medium\n4.Low");

        ID = sc.nextInt();
        Name = sc.nextLine();
        Severity = sc.nextInt();
    }
}
