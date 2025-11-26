import java.util.Scanner;

public class Prob5 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of array: ");
        int n = input.nextInt();
        double[] arr = new double[n];
        for(int i = 0; i < n; i++){
            System.out.print("Enter array element " + (i + 1) + ": ");
            arr[i] = input.nextDouble();
        }
        calculateEven(arr, n);
    }
    public static void calculateEven(double[] arr, int n){
        double sum = 0;
        int count = 0;
        for(int i = 0; i < n; i++){
            if(arr[i] % 2 == 0){
                sum += arr[i];
                count++;
            }
        }
        System.out.println("Sum: " + sum);
        System.out.println("Count: " + count);
    }
}