class Decimal{
    String convert(int n){
        String res=" ";
        int rem;
        while(n>0){
            rem=n%2;
            res=rem+res;
            n=n/2;
        }
        return res;
    }
    public static void main(String[]args){
        Decimal obj = new Decimal();
        int n=25;
        String result=obj.convert(n);
        System.out.println("decimal conversion:"+result);
    }
}
