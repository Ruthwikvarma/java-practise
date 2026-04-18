public class Laptop extends Product{

    String ssd;
   

   
    Laptop(String brand,double price,String ssd){
       super(brand,price);
       this.ssd=ssd;
    }

    public void LaptopDetails(){
        System.out.println("brand:"+brand);
        System.out.println("price:"+price);
        System.out.println("ssd:"+ssd);
        System.out.println("-----------------");
    }
  
            
}
