public class variables{
    //instance variables:use this variable when the value differes for each object,can access using this.variablename/objectname.variablename
    String name="sudheer";
   //staic variable :use this varible when value is to be shared acress all objects,simply this are related to entire class.can acess using classname.variablename
   static int marks=9;
    //static int marks=11;
    //priority-order:1.local variable2.instance variable 3.static variabels
    void display(){
      //local variable:this variable can be accessed/manipulate within the this method only 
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