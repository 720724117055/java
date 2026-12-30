
class Octaltobinary{

    String convert(int num) {

        String res = "";

        while (num > 0) {

            int rem = num % 10;

            String binary = "";

            while (rem > 0) {

                int r = rem % 2;

                binary = r + binary;

                rem = rem / 2;
            }
            while (binary.length() < 3) {
                binary = "0" + binary;
            }

            res = binary + res;

            num = num / 10;
        }
        int i = 0;

        while (i < res.length() - 1 &&
               res.charAt(i) == '0') {
            i++;
        }

        return res.substring(i);
    }

    public static void main(String[] args) {

        Octaltobinary obj = new Octaltobinary();

        int num = 25;

        String result = obj.convert(num);

        System.out.println("Binary: " + result);
    }
}
