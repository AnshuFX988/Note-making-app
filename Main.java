import java.util.*;

public class Main {
    public static void main(String[] args) throws MyException{
        Scanner sc = new Scanner(System.in);
        int task;
        String name = "";
        String note = "";

        HashMap<String,String> Notes = new HashMap<>();
        do {
            // ask user what he wants to do
            System.out.println("Create Note : 1");
            System.out.println("Delete Note : 2");
            System.out.println("Update Note : 3");
            System.out.println("View All Notes : 4");
            System.out.println("Search Notes : 5");
            System.out.println("Exit : 6");
            task = sc.nextInt();
            if(task !=1 && task !=2 && task !=3 && task !=4 && task !=5 && task !=6 ){
                throw new MyException("Enter Only : 1 2 3 4 5 6");
            }

            sc.nextLine();

            // perform operation
            if (task ==1){
                System.out.println("Enter Note Name");
                name = sc.nextLine();
                System.out.println("Enter Note ");
                note = sc.nextLine();
                Notes.put(name , note);
                System.out.println("Note Created Successfully");
            } else if (task ==2) {
                System.out.println("Enter Note Name");
                name = sc.nextLine();
                if (Notes.containsKey(name)){
                    Notes.remove(name);
                    System.out.println("Note Deleted Successfully");
                } else {
                    System.out.println("Note Not Found!!");
                }
            } else if (task==3) {
                System.out.println("Enter Note Name Which U Want To Change");
                name = sc.nextLine();
                System.out.println("Enter Note To Change");
                note = sc.nextLine();
                Notes.put(name, note);
                System.out.println("Note Updated Successfully");
            } else if(task==4) {
                System.out.println("All Notes");
                Notes.forEach((key, value) ->System.out.println(key +" : "+ value));
                System.out.println("All Note Printed Successfully");
            } else if (task==5) {
                System.out.println("Enter Note Name To Search");
                name= sc.nextLine();
                if (Notes.containsKey(name)){
                    System.out.println(name +" : "+ Notes.get(name));
                } else {
                    System.out.println("Notes Not Found");
                }

            } else if (task==6) {
                System.out.println("Exiting");
                break;
            }
        } while (task != 6);
        sc.close();
    }
}

