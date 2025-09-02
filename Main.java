import java.util.*;

public class Main {
    public static void main(String[] args) throws MyException{
        Scanner sc = new Scanner(System.in);
        String yesNo = "";
        // for taking user want to take not or not
        System.out.println("If u want to create note then Y othervise N");
        yesNo = sc.nextLine();
        if (!yesNo.equalsIgnoreCase("Y") && !yesNo.equalsIgnoreCase("N")) {
            throw new MyException("Enter only Y or N");
        }

        // now create array and store notes data
        ArrayList<String> notes = new ArrayList<>();
        do {
            System.out.println("Enter Your Note");
            String note = sc.nextLine();
            notes.add(note);

            System.out.println("Y for take another note and N for no");
            yesNo = sc.nextLine();
            if (!yesNo.equalsIgnoreCase("Y") && !yesNo.equalsIgnoreCase("N")){
                throw new MyException("Enter only Y or N");
            }
            sc.nextLine();
        } while (yesNo.equalsIgnoreCase("Y"));
        sc.close();
    }
}
