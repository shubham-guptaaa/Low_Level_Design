package SOLIDDesignPrinciple;

import java.util.ArrayList;
import java.util.List;

class Product{
    public String name;
    public double price;

    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }
}
// Violating SRP: ShoppingCart is handling multiple responsibilities
class ShoppingCart{

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public List<Product> getProducts() {
        return products;
    }

    // Calculate total price
    public double calcPrice(){
        double total = 0;
        for(Product p : products){
            total += p.price;
        }
        return total;
    }
    //generate invoice
    // 2. Violating SRP - Prints invoice (Should be in a separate class)
    public void printInvoice(){
        System.out.println("Shopping Cart invoice:");
        for(Product p : products){
            System.out.println("Product: "+p.name+" Price: "+p.price);
        }
        System.out.println("Total: "+calcPrice());
    }
    public void saveToDatabase() {
        System.out.println("Saving shopping cart to database...");
    }
}
public class SRP {
    public static void main(String[] args) {
        ShoppingCart sc = new ShoppingCart();
        sc.addProduct(new Product("Laptop",41000));
        sc.addProduct(new Product("Iphone",141000));
        sc.printInvoice();
        sc.saveToDatabase();
    }

}
