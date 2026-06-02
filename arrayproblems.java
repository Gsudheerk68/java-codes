public class arrayproblems{
public static void main(String[] args){
    //array problems
    //find sum of array
    int[] arr={1,2,3,4};
    int sum=0;
    for(int num:arr){
        sum=sum+num;
    }
    System.out.println("sum of array elements is"+ " "+sum);
    //find maximum element of an array
    int max=arr[0];
    for(int num:arr){
        if(num>max){
            max=num;
        }
    }
    System.out.println("maximum number among all elemnts of array:"+ " "+max);
    //reverse an array
    System.out.println("reverse of an array");
    for(int i=arr.length-1;i>=0;i--){
        System.out.println(arr[i]);
    }
    //this above coee just prints elements of array in reverse order
    //to make the array reverse in memory too we have to swap the start and elements
   
    int end=arr.length-1;
    for(int start=0;start<end;start++){
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
        end--;
    }
    //traversing thereverse array
    System.out.println("traversing the reverse array");
    int even=0;
    int odd=0;
    for(int i=0;i<arr.length;i++){
        System.out.println(arr[i]);
        if(arr[i]%2==0){
            even+=1;
        }
        else{
            odd+=1;
        }
    }
    System.out.println("number of even numbers in arr array:"+even);
    System.out.println("number of odd numbers in arr array:"+odd);
    //linear search of an element in a array
    int k=10;
    boolean found=false;
    for(int num:arr){
        if(num==k){
            found=true;
        }
    }
       System.out.println(found?"element found":"elemnt not found");
       //second largest elent in a array
       
}
}