import java.util.Arrays;
public class Logwindow {
    public static double[] extractWindow(double[] samples, int start, int end) {
        if (start < 0 || start > end) {
            throw new IllegalArgumentException("Invalid start or end value");
        }
        double[] result = Arrays.copyOfRange(samples, start, end);
        return result;
    }
    public static void main(String[] args) {
        double[] samples = {10.5, 20.5, 30.5, 40.5, 50.5};
        int start = 2;
        int end = 7;
        double[] result = extractWindow(samples, start, end);
        System.out.println("Original Array: " + Arrays.toString(samples));
        System.out.println("Extracted Array: " + Arrays.toString(result));
    }
}
