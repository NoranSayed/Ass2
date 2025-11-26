import java.util.Scanner;

public class Prob4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of array: ");
        int n = input.nextInt();
        double[] arr = new double[n];
        for(int i = 0; i < n; i++){
            System.out.print("Enter array element " + (i + 1) + ": ");
            arr[i] = input.nextDouble();
        }
        double Min = getMin(arr, n);
        System.out.println("Min: " + Min);
    }
    public static double getMin(double[] arr, int n){
        double minIndex = arr[0];
        for (int i = 0; i < n; i++){
            if (arr[i] < minIndex){
                minIndex = arr[i];
            }
        }
        return minIndex;
    }
}
