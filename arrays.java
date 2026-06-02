import java.util.Scanner;
public class arrays {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //declaring and initializing an array
        //method1
        int[] arr={1,2,3,4};
        //method2
        //storing elements of array through input from user
        //first create a empty array with specified size
        int[] arr1=new int[5];
        //use for loop to store elements in array
        for(int i=0;i<arr1.length;i++){
            arr1[i]=sc.nextInt();
        }
        //accessing elements through enhanced for loop
        System.out.println("the elements of array:");
        for(int num:arr1){
           
            System.out.println(num+' ');
        }
    }
    
}
