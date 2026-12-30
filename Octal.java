
class Octal {

    String convert(int num) {

        if (num == 0) {
            return "0";
        }

        String res = "";

        while (num > 0) {

            int rem = num % 8;

            res = rem + res;

            num = num / 8;
        }

        return res;
    }

    public static void main(String[] args) {

        Octal obj = new Octal();

        int num = 83;

        String result = obj.convert(num);

        System.out.println("Octal: " + result);
    }
}
