public class Bolu extends Dolu{
    int a=100;
    public void view(){
        int a=100;
        System.out.println(a);
        
        System.out.println(super.a);

    }
    public static void main(String[] args) {
        Bolu b1=new Bolu();
        b1.view();
    }
    
}
