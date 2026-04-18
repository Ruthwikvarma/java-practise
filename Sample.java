public class Sample {
   
    public static  void view(int a,int b){

        System.out.println("the addition of two numbers are:"+(a+b));
    }
    public static void view(int a,int b,int c){
      
        System.out.println("the addition of three numbers:"+(a+b+c));
    }
    public static void view(int a,int b,int c,int d){
       
        System.out.println("the addition of fourbers:"+(a+b+c+d));
    }
    public static void main(String[] args) {
       view(10,20);
       view(10, 20, 30);
       view(10, 20, 30, 40);
      
    }
}
