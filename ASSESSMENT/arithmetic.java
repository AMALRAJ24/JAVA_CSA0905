
import java.util.Scanner;
public static class arithmetic{
    arithmetic(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number 1: ");
        int a = sc.nextInt();
        System.out.print("Enter number 2: ");;
        int b = sc.nextInt();

        int sum  = a + b;
        int diff = a-b;
        System.out.println("Addition: "+sum);
        System.out.println("Difference: " + diff);
    }
    void display(){
        System.out.println("Code executed Successfully!");
    }
}
public static void main(String[] args){
    arithmetic ac = new arithmetic();
    ac.display();
}