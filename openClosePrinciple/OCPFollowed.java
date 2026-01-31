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
    private  final List<ProductFollowed> products = new ArrayList<>();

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
    private final ShoppingCartFollowed cart;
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


// <-- Followed the open close principle
// <-- We create the interface which help to create a multiple class with features
interface DBPercistance{
    void save(ShoppingCartFollowed cart);
}

class SQLPercistance implements DBPercistance{
    @Override
    public void save(ShoppingCartFollowed cart){
        System.out.println("Save to SQL");
    }
}

class MongoDBPercistance implements DBPercistance{
    @Override
    public void save(ShoppingCartFollowed cart){
        System.out.println("Save to MongoDB");
    }
}

class FileDBPercistance implements DBPercistance{
    @Override
    public void save(ShoppingCartFollowed cart){
        System.out.println("Save to File");
    }
}


public class OCPFollowed {
    public static void main(String[] args) {
        ShoppingCartFollowed cart = new ShoppingCartFollowed();
        cart.setProducts(new ProductFollowed("Laptop",430000));
        cart.setProducts(new ProductFollowed("Processor",4900));

        ShoppingCartPrinter print = new ShoppingCartPrinter(cart);
        print.invoice();

        DBPercistance sql = new SQLPercistance();
        DBPercistance mongoDB = new MongoDBPercistance();
        DBPercistance file = new FileDBPercistance();

        sql.save(cart);
        mongoDB.save(cart);
        file.save(cart);

    }
}
