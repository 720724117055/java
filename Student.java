class Student{
    private int rollno=101;
    String name="malik";
    public int age=25;

    private void showrollno(){
        System.out.println("roll no:"+rollno);
    }
}
public class main{
    public static void main(String[]args){
        Student s=new Student();
        s.showrollno();
    }
}