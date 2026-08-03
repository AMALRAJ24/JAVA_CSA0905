import java.util.ArrayDeque;

public class arraydequeue {
    public static void main(String[] args){

        ArrayDeque<String> PK = new ArrayDeque<>();
        PK.add("Car 1");
        PK.add("Car 2");
        System.out.println(PK);

        PK.addFirst("Ambulance");
        System.out.println(PK);
        System.out.println("Vehicle exits: ");
        PK.removeFirst();

        System.out.println(PK);
//        AD.add(10);
//        AD.add(20);
//        AD.add(30);
//        AD.add(40);
//        AD.add(50);
//
//
//        //adding the element using addFirst()
//        AD.addFirst(100);
//        AD.addFirst(200);
//        AD.addFirst(300);
//
//
//        //removing the element using poll.
//        while(!AD.isEmpty()){
//            System.out.println(AD.poll());
//        }
//        System.out.println(AD); // printing the queue
//
//        AD.addFirst(100);
//        AD.add(200);
//        AD.addLast(300);
//        System.out.println(AD);
//        System.out.println(AD.peek());
    }
}
