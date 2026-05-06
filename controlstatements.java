import java.util.Scanner;
public class controlstatements {
    //tip:import statements must be outside the class
   //if else
   //code for elgibility of driving license
   
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your age:");
    int age=sc.nextInt();
    if(age>=18){
        System.out.println("you are elgible for driving license");
    }
    else{
        System.out.println("you are not elgible");
    }
    //generate grade based on marks
    //using if-else if -else to check multiple conditions
    System.out.println("enter your marks");
    int marks=sc.nextInt();
    if(marks>=40 && marks < 50){
        System.out.println("E");
    }
    else if(marks>=50 && marks<60){
        System.out.println("D");
    }
    else if(marks>=60 && marks<70){
        System.out.println("c");
    }
    else if(marks>=70 && marks<80){
        System.out.println("B");
    }
    else if(marks>=80 && marks<90){
        System.out.println("A");
    }
    else if(marks>=90 && marks<100){
        System.out.println("EX");
    }
    else{
        System.out.println("enter correct marks");
    }
   
   //nested if
   if(age>13){
        if(age<=19){
            System.out.println("you are a tenneager");
        }
        else{
            System.out.println("you are a adult");
        }
   }
   else{
    System.out.println("you are a child");
   }
   //switch
   // print grade based on marks using switch 
   switch(marks/10){
    //case //case valuse should always be constants marks>=80 && marks<90:
    case 8:
        System.out.println("A");
        break;
    case 7:
        System.out.println("B");
        break;
    case 6:
        System.out.println("C");
        break;
    case 5:
        System.out.println("D");
        break;
    case 9:
        System.out.println("EX");
        break;
    default:
    System.out.println("enter valid marks");
   }
//loops
//for loop
   //print upto n numbers
   
   for( int i=1;i<=age;i++){
    System.out.println(i);
    System.out.println("super");
   }
   int i=1;
   while(i<=age){
    if(i==10){
        continue;
    }
    System.out.println(i);
    
    i++;
   }
   }
}
