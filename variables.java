public class variables{
    //instance variables
    String name="sudheer";
   //staic variable 
   static int marks=9;
    //static int marks=11;
    void display(){
      //local variable 
        int marks=10;
        System.out.println(marks);
    }
    public static void main(String[] args){
            
            variables obj=new variables();
            System.out.println(variables.marks+obj.name);
            obj.display();
    }
    /*types of variables
    local varibles--declared inside methods which have only local access
    instance varibles-- also called as non static variables which are declared outside of methods,constructors,block and can be initialized using constructors or instance blocks.
    scope of instance varibles is through out the class except in static 
    static variables--declared using static key word inside class nd outside any method do not require objects to initialized.this can be accessed via class name only.
    */
}