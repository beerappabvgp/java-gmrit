import com.product.model.Product;

public class Main {
    public static void main(String[] args) {
        Product p = new Product("Mobile", 10000);
        System.out.println("price is : " + p.getPrice());
        System.out.println("Name is : " + p.getName());
        System.out.println(p.price); // error 
    }
}
