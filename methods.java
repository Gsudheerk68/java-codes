public class methods {
    //method declaration
    public static int add(int a,int b){
        return a+b;
    }
    //overloaded methods
    public static int add(int a,int b,int c){
        return a+b+c;
    }
    //varargs--variable arguments in a method
    public static int add(int ...x){
        int sum=0;
        for(int num:x){
            sum+=num;
        }
        System.out.println(sum);
        return sum;
        
    }

    public static void main(String[] args){
        System.out.println(add(2,3));
        System.out.println(add(1,2,3));
        System.out.println(add(1,2,34,5,6));

    }
}
