import java.util.Scanner;

public class Prob2 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int num = getNumOfElements(arr);
        System.out.println("Number of elements: " + num);
    }
    public static int getNumOfElements(int[] arr){
        int count = 0;
        for (int i = 0; i < arr.length; i++){
            count++;
        }
        return count;
    }
}
