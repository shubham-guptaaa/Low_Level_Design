import java.util.List;
import java.util.ArrayList;
public class Cart {
    private Restaurants restaurant;
    private List<MenuItems> items = new ArrayList<>();

    public Cart(){
        restaurant = null;
    }

    public void addToCart(MenuItems item){
        if(restaurant==null){
            System.err.println("Cart: Set a restaurant before adding items.");
            return;
        }
        items.add(item);
    }

    public double getTotalCost(){
        double sum = 0;
        for(MenuItems it : items){
            sum += it.getPrices();
        }
        return sum;
    }

    public boolean isEmpty(){
        return restaurant == null || items.isEmpty();
    }

    public void clear() {
        items.clear();
        restaurant = null;
    }

    public void setRestaurant(Restaurants r) {
        restaurant = r;
    }

    public Restaurants getRestaurant() {
        return restaurant;
    }

    public List<MenuItems> getItems() {
        return items;
    }

}
