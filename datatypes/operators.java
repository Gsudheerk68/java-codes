public class operators {
    public static void main(String[] args){
        //operators are symbols used to perform mathematic operations on variables and data values
        //1.Arithmatic operators +,-,*,/,%
        //unary operators ++,--,!
        //relational operators ==,!=,>,<,<=,>=
        //logical operators &&,||,!
        //assignment operators +=,-=,*=,/=,%=
        //bitwise operators &,^,~,>>,<< converts the data values into bits and reurns in existed datype format
        //ternary operator:it is functions as if else statement
        //syntax:condition ? true:false;
        int a=10,b=20;
        int val=a>b?a:b;
        System.out.println(val);
        //instanceof operator:checks object type
        String name="sudheer";
        System.out.println(name instanceof String);
        //precedence of operators high to low
        /*unary operators:++,--
        arithmetic *,/,%
        arithmetic +,-
        relational :> <
        ==,!=
        && || logical operators
        +=,-= assignmemnt operators
        */

    }
}
