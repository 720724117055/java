class Employee{
    int id; 
    String name;
    double basicsalary;

    Employee(){

    }
    Employee(int id,String name,double basicsalary){
        this.id=id;
        this.name=name;
        this.basicsalary=basicsalary;
    }
} 
class Manager extends Employee{
    double bonuspercentage;
    int teamsize;

    Manager(){

    }

    Manager(int id,String name,double basicsalary,double bounspercentage,int teamsize){
        super(id, name, basicsalary);

        this.bonuspercentage=bounspercentage;
        this.teamsize=teamsize;
    }
  
    double calculatesalary(){
        double bonus=basicsalary * bonuspercentage / 100;
        return basicsalary+bonus;
    }    
    void display(){
        System.out.println("employee id="+ id);
        System.out.println("employee name="+ name);
        System.out.println("employee basicsalary="+ basicsalary);
        System.out.println("employee bonuspercentage="+ bonuspercentage);
        System.out.println("team size="+ teamsize);
        System.out.println("total salry="+ calculatesalary());
        System.out.println("------------------------");
    }    
}
public class EmployeePayroll{
    public static void main(String[] args){
        Manager m1 = new Manager(101,"john",50000,20,10);
        Manager m2 = new Manager();
        m2.id=102;
        m2.name="david";
        m2.basicsalary=40000;
        m2.bonuspercentage=15;
        m2.teamsize=5;
    
        System.out.println("Manager 1 details:");
        m1.display();
        System.out.println("Manager 2 details:");
        m2.display();
    }    
}