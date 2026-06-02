public class twodarrays {
    public static void main(String[] args){
        //create two dimension array:an array which consist of arrays as elemnts
        int[] odd={1,3,5,7,9};
        int[] even={2,4,6,8};
        int[][] numbers={even,odd};
        //traversing of 2d array with enhanced for loop
        for(int num[]:numbers){
            for(int num1:num){
                System.out.println(num1);
            }
        }
    }
}
