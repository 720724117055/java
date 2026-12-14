import java.util.Arrays;
public class Unsignedheader{
    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }
    public static void main(String[] args) {
        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};
        int result1 = compareUnsignedHeaders(a, b);
        int result2 = compareUnsignedHeaders(a, c);
        System.out.println("200 compared with 50: " + result1);
        System.out.println("200 compared with 127: " + result2);
        assert result1 > 0 : "200 should be greater than 50";
        assert result2 > 0 : "200 should be greater than 127";
        System.out.println("All assertions passed!");
    }
}
