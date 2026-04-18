public class Electronics extends Product {
    String type;
    String model;
    Electronics(String brand,double price,String type,String model){
        super(brand, price);
        this.type=type;
        this.model=model;

    }
        public void ElectronicsDetails(){
            System.out.println("type:"+type);
            System.out.println("model:"+model);
        }
    
    
}
