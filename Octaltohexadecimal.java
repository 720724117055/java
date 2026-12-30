
class Octaltohexadecimal{
   String octalToBinary(String octal) {

        String res = "";

        while (octal.length() > 0) {

            int digit = octal.charAt(octal.length() - 1) - '0';

            String binary = "";
            for (int i = 0; i < 3; i++) {

                int rem = digit % 2;

                binary = rem + binary;

                digit = digit / 2;
            }

            res = binary + res;

            octal = octal.substring(0, octal.length() - 1);
        }

        return res;
    }


    String binaryToHex(String binary) {

        String res = "";

        int i = binary.length() - 1;

        while (i >= 0) {

            int sum = 0;
            int place = 1;
            for (int j = 0; j < 4; j++) {

                if (i >= 0) {

                    int bit = binary.charAt(i) - '0';

                    sum = sum + bit * place;

                    place = place * 2;

                    i--;
                }
            }

            char hex;

            if (sum < 10) {
                hex = (char) (sum + '0');
            } 
            else {
                hex = (char) (sum - 10 + 'A');
            }

            res = hex + res;
        }
        int k = 0;

        while (k < res.length() - 1 &&
               res.charAt(k) == '0') {

            k++;
        }

        return res.substring(k);
    }


    public static void main(String[] args) {

        Octaltohexadecimal obj = new Octaltohexadecimal();

        String octal = "725";

        String binary = obj.octalToBinary(octal);

        String hex = obj.binaryToHex(binary);

        System.out.println("Octal      : " + octal);

        System.out.println("Binary     : " + binary);

        System.out.println("Hexadecimal: " + hex);
    }
}
