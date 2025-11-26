import java.util.Scanner;

public class Prob6 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of array: ");
        int n = input.nextInt();
        double[] arr = new double[n];
        for(int i = 0; i < n; i++){
            System.out.print("Enter array element " + (i + 1) + ": ");
            arr[i] = input.nextDouble();
        }
        int count2 = count2(arr, n);
        System.out.println("count2: " + count2);
    }
    public static int count2(double[] arr, int n){
        int count = 0;
        for(int i = 0; i < n; i++){
            if(arr[i] == 2){
                count++;
            }
        }
        return count;
    }
}
