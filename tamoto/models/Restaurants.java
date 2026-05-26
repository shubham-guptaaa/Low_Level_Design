import java.util.List;
import java.util.ArrayList;
public class Restaurants {

    private static int nextRestaurantId = 0;
    private int restaurantId;
    private String name;
    private String location;
    private final List<MenuItems> menu = new ArrayList<>();

    public Restaurants(String name, String location){
        this.name = name;
        this.location = location;
        this.restaurantId = ++nextRestaurantId;
    }

    public String getName(){
        return name;
    }

    public void setName(String n){
        name = n;
    }

    public String getLocation(){
        return location;
    }

    public void setLocation(String loc){
        location = loc;
    }

    public List<MenuItems> getMenuItems(){
        return menu;
    }

    public void setMenuItems(MenuItems items){
        menu.add(items);
    }
}
