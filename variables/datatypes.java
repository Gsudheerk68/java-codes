public class datatypes{
        //static variables
       static  int money;
       static  double values;
        static boolean decisions;
    
        
        public static void main(String[] args){
        /*primitive datatypes
        non-primitive or reference datatypes
        rules of variable names
        heap vs stack
        type casting 
        type conversion
        defaullt values of data types in instance variables and static variables
        final keyword
        */
        //primitive stores actual values directly,stack memory and size is fixed
        int marks=10;
        double price=22.4;
        char letter='s';
        float radius=2.4f;
        long length=2222L;
        boolean decision=false;
        //reference datatypes:stores reference/address of variables,heap memory,size is not fixed
        //string classes arrays interfaces
        //using final keyword:it is used for constants which allows not to change the value
        final int breadth=20;
        //type casting
        //small to large-- automatic
        double mark=marks;
        System.out.println(mark);
        //large to small --manual
        int prices=(int) price;
        System.out.println(prices);
        //type casting--manual,type conversion--automatic by java
        System.out.println(datatypes.money);
        System.out.println(datatypes.values);
        System.out.println(datatypes.decisions);
            //tip:do not write statements like println dircly in class,write them in methods,constructors,...
            //boolean initialization do not use "" if we use
            //it makes a boolean value into a string value

        }
}