import java.util.Scanner;

public class Prob8 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter target search: ");
        int n = input.nextInt();
        double[] arr = {3,7,20,23,28,30,31,37,45};
        int target = binarySearch(arr, n);
        System.out.println("Target element is " + target);
    }
    public static int binarySearch(double arr[], int x) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == x)
                return mid;
            if (arr[mid] < x)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }
}
