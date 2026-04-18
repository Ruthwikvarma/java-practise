import java.util.*;

public class Admin{
    public static void FoodDetails(Restaurent s){
        if(s instanceof Dosa){
            Dosa d=(Dosa)s;
            System.out.println("Restaurent Name:"+d.name);
            System.out.println("price:"+d.price);
            System.out.println("you ordered dosa");

        }
         else if(s instanceof Idly){
            Idly i=(Idly)s;
            System.out.println("Restaurent Name:"+i.name);
            System.out.println("price:"+i.price);
              System.out.println("you ordered idly");

        }
        else{
            Puri p=(Puri)s;
            System.out.println("Restaurent Name:"+p.name);
            System.out.println("price:"+p.price);
              System.out.println("you ordered puri");

        }
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        Restaurent r=new Restaurent();
        System.out.println("welcome to Restaurent:"+r.name);
        System.out.println("------------------------------");
       
        boolean b=true;
        while(b){
            System.out.println("1.dosa\n2.idly\n3.puri\n4.exit");
            System.out.println("enter your choice:");
            int choice =sc.nextInt();
        
        switch (choice) {
            case 1:
                FoodDetails(new Dosa ());
                break;
            case 2:
                FoodDetails(new Idly ());
                break;
            case 3:
                FoodDetails(new Puri ());
                break;
            case 4:
                b=false;
                System.out.println("thank you");
                break;
        
            default:
                
                System.out.println("invalid");
                break;
}
           System.out.println("-------------");
        }
        
    }

        

}
    
    