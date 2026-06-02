package controlstatements;
public class PrimeNumberFinder {
    public static void main(String[] args){
       
        //print prime numbers between 1 to 100
        for(int n=2;n<=100;n++){
            boolean isPrime=true;
            for(int i=2;i<=Math.sqrt(n);i++)/*tip:we have to check divisibility up to sqaure root of n*/{
            if(n % i== 0){
                isPrime=false;
            
            }
        }
        if(isPrime){
        System.out.println(n);
        }
    }
}
}
