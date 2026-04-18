public class PersonDriver {
    public static void PersonDetails(Person p){
        System.out.println("name:"+p.name);
        System.out.println("age:"+p.age);
        System.out.println("---------------  ");
    }
    public static void main(String[] args) {
        Person p1=new Person("ruthwik", 1);
        Person p2=new Person("banti", 2);

        PersonDetails(p1);
        PersonDetails(p2);

        


    }
}
