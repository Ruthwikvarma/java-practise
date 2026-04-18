public class FatherDriver {

    public static void main(String[] args) {
       
        Father f1=new Son();
        Father f2=new Daughter();
        Daughter d1=(Daughter)f2;
       
        


        Son s1=(Son)f1;
        System.out.println(f1 instanceof Son);
        System.out.println(f2 instanceof Daughter);
        System.out.println(f1 instanceof Daughter );
        System.out.println(f2 instanceof Son);

          
    
}}
