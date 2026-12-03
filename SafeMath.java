public class SafeMath {
    static long add(int a, int b) {
        long result = (long) a + b;
        if (result > Integer.MAX_VALUE ||
            result < Integer.MIN_VALUE) {
            throw new ArithmeticException(
                "Integer overflow in addition");
        }
        return result;
    }
    static long multiply(int a, int b) {
        long result = (long) a * b;
        if (result > Integer.MAX_VALUE ||
            result < Integer.MIN_VALUE) {
            throw new ArithmeticException(
                "Integer overflow in multiplication");
        }
        return result;
    }
    static byte toByte(int value) {
        if (value < Byte.MIN_VALUE ||
            value > Byte.MAX_VALUE) {
            throw new ArithmeticException(
                "Byte overflow: value cannot fit in byte");
        }
        return (byte) value;
    }
    public static void main(String[] args) {
        try {
            long result = add(Integer.MAX_VALUE, 1);
            System.out.println("Addition: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        try {
            long result = multiply(100000, 100000);
            System.out.println("Multiplication: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        try {
            byte result = toByte(200);
            System.out.println("Byte value: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
