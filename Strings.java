public class Strings {
    public static void main(String[] args){
        //declaring a string and initialization
        String name="sudheer";
        System.out.println(name);
        //stringmethods
        System.out.println(name.charAt(0));
        System.out.println(name.toUpperCase());
        System.out.println(name.length());
        System.out.println(name.indexOf('e'));
        System.out.println(name.lastIndexOf('e'));
        System.out.println(name.replace('e','i'));
        //listed below is very important method
        System.out.println(name.equals("sudhiir"));
        System.out.println(name.contains("e"));
        //substring
        System.out.println(name.substring(0,4));
    }
}
