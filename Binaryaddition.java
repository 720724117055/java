class Binaryaddition{
    String add(String a,String b){
        int i = a.length()-1;
        int j = b.length()-1;
        int c=0;
        int b1,b2,sum;
        String res=" ";
        while(i>=0||j>=0||c!=0){
            b1=(i>=0)?a.charAt(i)-'0':0;
            b2=(j>=0)?b.charAt(j)-'0':0;
            sum=b1+b2+c;
            res=(sum%2)+res;
            c=sum/2;
            i--;
            j--;
        }
        return res;
    }
    public static void main(String[]args){
        Binaryaddition obj = new Binaryaddition();
            String a ="1101";
            String b ="1011";
            String result=obj.add(a,b);
            System.out.println("Binary Addition:"+result);
    }
}