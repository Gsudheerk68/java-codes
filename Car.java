public class Car {
    //tip:main method should always [present inside a class
    //tip2:we cannot create a method inside a constructor 
    //in the object oriented programming we group variables and methods in a single unit called class
    //creating a class with attributies
    int year;
    int serial;
    String company;
    //using constructor
    Car(int year,int serial,String company){
        this.year=year;
        this.serial=serial;
        this.company=company;
    }
    //creating method for the class 
     void display(){
        System.out.println(this.year+this.serial+this.company);
    }
    
    public static void  main(String[] args){
        //cretaing object for car class
        Car c1=new Car(2021,2024,"TOYOTO");
        Car c2=new Car(2024,202,"TATA");
        //using the objects created
        System.out.println(c1.year+" "+c1.company+" "+c1.serial);
        //array of objects
        Car[] cars={c1,c2};
        //traverse the cars array
        for(Car num:cars){
           num.display();
        }
    
    }
}

