public class Product {
    String brand;
    double price;
    Product(String brand,double price){
        this.brand=brand;
        this.price=price;
    }
    public void ProductDetails(){
        System.out.println("brand:"+brand);
        System.out.println("price:"+price);
        System.out.println("-------------------");
    }
    
}
