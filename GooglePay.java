import java.util.*;

class GooglePay{
    //hide data 
     int pin=12345;
     private double balance=5500000;
    
     //geeter method

     public double getBalance(){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER UPIPIN NO:");
        int upipin=sc.nextInt();
        if(upipin==pin){
            return balance;
        }
        else{
            return 0;
        }
     }
}
