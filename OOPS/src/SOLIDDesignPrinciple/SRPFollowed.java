package SOLIDDesignPrinciple;

import java.util.ArrayList;
import java.util.List;

class ProductFollowed{
    public String name;
    public double price;
    ProductFollowed(String name, double price){
        this.name = name;
        this.price = price;
    }
}
class ShoppingCartFollowed{
    private  List<ProductFollowed> products = new ArrayList<>();

    public List<ProductFollowed> getProducts() {
        return products;
    }

    public void setProducts(ProductFollowed p) {
        products.add(p);
    }
    public double calcTotalPrice(){
        double total = 0;
        for(ProductFollowed p : products){
            total += p.price;
        }
        return total;
    }
}

class ShoppingCartPrinter{
    private ShoppingCartFollowed cart;
    public ShoppingCartPrinter(ShoppingCartFollowed cart) {
        this.cart = cart;
    }
    public void invoice() {
        System.out.println("Shopping Cart invoice:");
        for (ProductFollowed p : cart.getProducts()) {
            System.out.println("Product: " + p.name + " Price: " + p.price);
        }
        System.out.println("Total: "+cart.calcTotalPrice());
    }

}

class ShoppingCartDB{
    private ShoppingCartFollowed cart;
    public ShoppingCartDB(ShoppingCartFollowed cart){
        this.cart = cart;
    }
    public void cartDBStorage(){
        System.out.println("Item store in DB");
    }
}
public class SRPFollowed {
    public static void main(String[] args) {
        ShoppingCartFollowed cart = new ShoppingCartFollowed();
        cart.setProducts(new ProductFollowed("Laptop",430000));
        cart.setProducts(new ProductFollowed("Processor",4900));

        ShoppingCartPrinter print = new ShoppingCartPrinter(cart);
        print.invoice();

        ShoppingCartDB db = new ShoppingCartDB(cart);
        db.cartDBStorage();
    }
}
