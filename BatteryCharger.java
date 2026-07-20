import java.util.Arrays;
import java.util.Scanner;

public class BatteryCharger {

    public static void main(String[] args) {
        double[] arr = new double[1000000];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Math.random() * 100;
        }
        System.out.println("Median: " + median(arr) + ", Median1: " + median1(arr));
    }

    
    public static double median1(double[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        if (n % 2 == 1) {
            return arr[n / 2];
        } else {
            return (arr[n / 2 - 1] + arr[n / 2]) / 2.0;
        }
    }

    public static double median(double[] arr) {
        double low = Double.NEGATIVE_INFINITY;
        double high = Double.POSITIVE_INFINITY;
        int index = 0;
        int half = arr.length / 2;
        System.out.println(half + " / " + arr.length);
        while (index < arr.length) {
            double v = arr[index];
            if(v > low && v < high) {
                int nLows = 0;
                int nHighs = 0;
                int nEq = 0;
                for (double value : arr) {
                    if (value < v) {
                        nLows++;
                    } else if (value > v) {
                        nHighs++;
                    } else {
                        nEq++;
                    }
                }
                if (nLows + nEq > half && nHighs + nEq > half) {
                    return v;
                }
                if(nLows + nEq> half) {
                    high = v;
                }
                if(nHighs + nEq> half) {
                    low = v;
                }
            }
            index++;

        }
        return (low + high) / 2;
    }

}
