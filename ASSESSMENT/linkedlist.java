import java.util.LinkedList;
import java.util.Scanner;

public class linkedlist {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        LinkedList<String> PQ = new LinkedList<>();
//        LK.add(10);
//        LK.add(20);
//        LK.add(30);
//
//        System.out.println(LK.peek());

        int k = 3;
        for(int i =0; i<k; i++){
            System.out.print("Enter you status: ");
            String status  = sc.nextLine();

            if(status.equals("vip")){
                PQ.addFirst("VIP");
            } else if (status.equals("normal")) {
                PQ.add("normal");
            }
        }
        System.out.println("Waiting list: ");
        System.out.println(PQ);
    }
}
