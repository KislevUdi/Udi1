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

    public static void main1(String[] args) {
        double batteryTarget = 12.6;
        double batteryIncreaseAmount = 0.06;
        double increaseRatio = 0.05;
        Scanner scanner = new Scanner(System.in);
        double batteryVoltage = 0.0;
        while (true) {
            System.out.print("Enter the current battery voltage: ");
            batteryVoltage = scanner.nextDouble();
            if (batteryVoltage < batteryTarget) {
                int cycles = 0;
                while(batteryVoltage < batteryTarget) {
                    batteryVoltage += batteryIncreaseAmount + (batteryTarget - batteryVoltage) * increaseRatio;
                    cycles++;
                    if(cycles % 3 == 0) {
                        System.out.printf("After %d cycles, battery voltage is: %.2f V%n", cycles, batteryVoltage);
                    }
                }
                System.out.printf("After %d cycles, battery is Fully Chargedn\n", cycles);
            } else {
                break;
            }
        }
        scanner.close();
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
