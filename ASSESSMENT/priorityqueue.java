import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class priorityqueue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        PriorityQueue<String> PQ = new PriorityQueue<>();

        PQ.add("Ravi");
        PQ.add("amal");
        PQ.add("sasi");
        PQ.add("saker");


        System.out.println("Waiting Queue: ");
        System.out.println(PQ);

        System.out.println("dispatch: ");
        System.out.println(PQ.poll());

        System.out.println("dispatch: ");
        System.out.println(PQ.poll());

        System.out.println("Waiting List: ");
        System.out.println(PQ);





    }
}
