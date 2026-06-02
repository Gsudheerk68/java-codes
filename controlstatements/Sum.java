package controlstatements;
import java.util.Scanner;
public class Sum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enetr a number");
        int num=sc.nextInt();
        //sum of digits of the number.continue this process untill the sum is a single digit
        //ex:922 sum=13 again sum the digits sum=4 now sum is a single digit stop
        //tip:to sum each digit of the number we use modulus operator instead of arrays concept
        while(num>=10){
            int sum=0;
            while (num>0){
                sum+=num%10;
                num /=10; //chopping last digit
                
            }
            num=sum;
        }
        System.out.println(num);
        sc.close();
    }
    
}
