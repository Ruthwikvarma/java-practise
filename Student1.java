public class Student1 extends Person1 {
    int sid;
    double cgpa;

    Student1( String name,int age,int sid,double cgpa){
        super(name,age);

        this.sid=sid;
        this.cgpa=cgpa;

    }

    public void Student1Details(){
        System.out.println("name:"+name);
        System.out.println("age:"+age);
        System.out.println("sid:"+sid);
        System.out.println("cgpa:"+cgpa);

    }
}
