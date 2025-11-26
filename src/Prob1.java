import java.util.Scanner;

public class Prob1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of array: ");
        int n = input.nextInt();
        double[] arr = new double[n];
        for(int i = 0; i < n; i++){
            System.out.print("Enter array element " + (i + 1) + ": ");
            arr[i] = input.nextDouble();
        }
        double summation = getSummation(arr, n);
        System.out.println("Summation: " + summation);
    }
    public static double getSummation(double[] arr, int n) {
        double sum = 0.0;
        for(int i = 0; i < n; i++){
            sum += arr[i];
        }
        return sum;
    }
}
