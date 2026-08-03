import java.util.Map;
import java.util.TreeMap;
import java.util.Scanner;

public class treemap{
    public static void main(String[] args){

        Map<Integer, String> tm = new TreeMap<>();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n1.Add book\n2.Show books\n3.Purchase\n\n99.Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Enter Book id: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Book name: ");
                    String name = sc.nextLine();

                    tm.put(id, name);
                    System.out.println("\t\tBook Added.");
                    break;
                case 2:
                    if(tm.isEmpty()){
                        System.out.println("\tNo Books\n");
                    }
                    else{
                        System.out.println("\tID"+"\tName");
                        tm.forEach((k,v) -> System.out.println("\t"+k+"\t"+v));
                    }
                    break;
                case 99:
                    System.out.println("Thank You");
                    return;
                default:
                    System.out.println("Invalid Choice");


            }
        }
    }
}

