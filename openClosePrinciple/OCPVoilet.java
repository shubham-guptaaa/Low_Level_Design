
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

    private final List<Product> products = new ArrayList<>();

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

    //  <-- This voilet the principle of the Open close Principle
    //  <-- A class should be open for extension but close for modification
    //  <-- Here we modify the class 
    public void saveToSQL() {
        System.out.println("Saving shopping cart to SQLdatabase...");
    }
    public void saveToMongoDB(){
        System.out.println("Saving to MongoDB");
    }
    public void saveToFile(){
        System.out.println("Save to File DB");
    }
}
public class OCPVoilet {
    public static void main(String[] args) {
        ShoppingCart sc = new ShoppingCart();
        sc.addProduct(new Product("Laptop",41000));
        sc.addProduct(new Product("Iphone",141000));
        sc.printInvoice();
        sc.saveToSQL();
        sc.saveToMongoDB();
        sc.saveToFile();
    }

}
