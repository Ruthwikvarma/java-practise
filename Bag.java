public class Bag {
    String brand;
    double price;
     Book b;
    
    Bag(String brand,double price){
        this.brand=brand;
        this.price=price;
    }

    public void BookDetails(String name,String author){
        b=new Book(name,author);
    }

    
}
