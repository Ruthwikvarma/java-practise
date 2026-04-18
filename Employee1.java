public class Employee1 extends Student1{
    int empid;
    double salary;
    Employee1(String name,int age,int sid,double cgpa,int empid,double salary){
        super(name,age,sid,cgpa);
        this.empid=empid;
        this.salary=salary;
    }
    public void Employee1Details(){
        System.out.println("name:"+name);
        System.out.println("age:"+age);
        System.out.println("sid:"+sid);
        System.out.println("cgpa:"+cgpa);

        System.out.println("empid:"+empid);
        System.out.println("salary:"+salary);
    }
    
    
}
