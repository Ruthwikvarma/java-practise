public class Demo {
    Demo(int a){
        System.out.println("ruthik");
    }
    Demo(){
        this(100);
        System.out.println("banti");
    }
    Demo(double b){
        this();
        System.out.println("aa");
    }
    public static void main(String[] args) {
        Demo d1=new Demo(2.4);
        
    }
    


    
}
