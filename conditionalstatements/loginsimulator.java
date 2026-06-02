package conditionalstatements;
import java.util.Scanner;
public class loginsimulator {
    public static void main(String[] args){
        //storing username and password
        String username="sudheerk68";
        String password="sudheer@888";
        //creting a scanner object to take inpout from user
        Scanner sc=new Scanner(System.in);
        System.out.println("eneter username");
        String user=sc.next();//next()--take only the input before first space nextLine():takes the entire input which we give
        System.out.println("eneter password");
        String passkey=sc.next();
        //creating conditional statements to allowor deny  access
        if(user.equals(username))/*tip:in java strings are compared with .equals() method*/{
            if(passkey.equals(password)){
                System.out.println("Access granted");
            }
            else{
                System.out.println("wrong password");
            }
        }
        else{
            System.out.println("user not found");
        }
        sc.close();

    }

}



