class Subtract{

    String subtract(String a, String b) {

        // Step 1: Make both binary numbers equal in length
        while (a.length() < b.length()) {
            a = "0" + a;
        }

        while (b.length() < a.length()) {
            b = "0" + b;
        }

        int n = a.length();

        // Step 2: Find 1's complement of b
        String ones = "";

        for (int i = 0; i < n; i++) {

            if (b.charAt(i) == '0') {
                ones = ones + "1";
            } else {
                ones = ones + "0";
            }
        }

        // Step 3: Find 2's complement
        String twos = "";
        int carry = 1;

        for (int i = n - 1; i >= 0; i--) {

            int bit = ones.charAt(i) - '0';

            int sum = bit + carry;

            twos = (sum % 2) + twos;

            carry = sum / 2;
        }

        // Step 4: Add a and 2's complement of b
        String result = "";
        carry = 0;

        int i = n - 1;

        while (i >= 0) {

            int b1 = a.charAt(i) - '0';
            int b2 = twos.charAt(i) - '0';

            int sum = b1 + b2 + carry;

            result = (sum % 2) + result;

            carry = sum / 2;

            i--;
        }

        // Step 5: Remove unnecessary leading zeros
        if (carry == 1) {

            int j = 0;

            while (j < result.length() - 1 &&
                   result.charAt(j) == '0') {
                j++;
            }

            return result.substring(j);
        }

        return "-" + twosComplementToDecimal(result);
    }

    // Convert negative binary result using 2's complement
    String twosComplementToDecimal(String result) {

        int n = result.length();

        String ones = "";

        for (int i = 0; i < n; i++) {
            ones = ones + (result.charAt(i) == '0' ? "1" : "0");
        }

        String magnitude = "";
        int carry = 1;

        for (int i = n - 1; i >= 0; i--) {

            int bit = ones.charAt(i) - '0';

            int sum = bit + carry;

            magnitude = (sum % 2) + magnitude;

            carry = sum / 2;
        }

        int j = 0;

        while (j < magnitude.length() - 1 &&
               magnitude.charAt(j) == '0') {
            j++;
        }

        return magnitude.substring(j);
    }

    public static void main(String[] args) {

        Main obj = new Main();

        String a = "1101";
        String b = "0101";

        String result = obj.subtract(a, b);

        System.out.println("First Binary Number  : " + a);
        System.out.println("Second Binary Number : " + b);
        System.out.println("Subtraction Result  : " + result);
    }
}