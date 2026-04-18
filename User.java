public class User {
    public static void main(String[] args) {
        GooglePay p1=new GooglePay();
        double d=p1.getBalance();

        if(d!=0){
            System.out.println("Amount is:"+d+"Rs");
        }
        else{
            System.out.println("invalid enter correct pin");
        }
        
        
    
}
}
