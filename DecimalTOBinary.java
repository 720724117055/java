
class DecimalTOBinary{

    String add(String a, String b) {

        int i = a.length() - 1;
        int j = b.length() - 1;

        int carry = 0;
        int d1, d2, sum;

        String res = "";

        while (i >= 0 || j >= 0 || carry != 0) {

            d1 = (i >= 0) ? a.charAt(i) - '0' : 0;
            d2 = (j >= 0) ? b.charAt(j) - '0' : 0;

            sum = d1 + d2 + carry;

            res = (sum % 10) + res;

            carry = sum / 10;

            i--;
            j--;
        }

        return res;
    }

    public static void main(String[] args) {

        DecimalTOBinary obj = new DecimalTOBinary();

        String a = "1234";
        String b = "5678";

        String result = obj.add(a, b);

        System.out.println("Decimal Addition: " + result);
    }
}
