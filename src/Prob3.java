import java.util.Scanner;

public class Prob3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of array: ");
        int n = input.nextInt();
        double[] arr = new double[n];
        for(int i = 0; i < n; i++){
            System.out.print("Enter array element " + (i + 1) + ": ");
            arr[i] = input.nextDouble();
        }
        double Max = getMax(arr, n);
        System.out.println("Max: " + Max);
    }
    public static double getMax(double[] arr, int n){
        double maxIndex = arr[0];
        for (int i = 0; i < n; i++){
            if (arr[i] > maxIndex){
                maxIndex = arr[i];
            }
        }
        return maxIndex;
    }
}
