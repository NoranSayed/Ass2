import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Prob7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of array elements: ");
        int n = input.nextInt();

        double[] arr = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter array element " + (i + 1) + ": ");
            arr[i] = input.nextDouble();
        }

        HashMap<Double, Integer> frequencyMap = countGeneral(arr);

        for (Map.Entry<Double, Integer> entry : frequencyMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static HashMap<Double, Integer> countGeneral(double[] arr) {
        HashMap<Double, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        return map;
    }
}