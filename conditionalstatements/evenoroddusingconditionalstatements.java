import java.util.Scanner;//tip:import must be outside the class
public class evenoroddusingconditionalstatements {
    
    public static void main(String[] args){
        System.out.println("enetr a numebr to check wether it is odd or even");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num % 2==0){
            System.out.println("it is a even number");
        }
        else{
            System.out.println("it is an odd number");
        }


    }
    
}
