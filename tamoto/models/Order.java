import tamoto.strategies.*;

import java.util.List;
import java.util.ArrayList;
public abstract class Order {

    private static int nextOrderId = 0;
    protected int orderId;
    protected User user;
    protected Restaurants restaurant;
    protected List<MenuItems> items;
    protected PaymentStrategy paymentStrategy;
    protected double total;
    protected String scheduled;
    
    public Order() {
        this.user = null;
        this.restaurant = null;
        this.paymentStrategy = null;
        this.total = 0.0;
        this.scheduled = "";
        this.orderId = ++nextOrderId;
    }
    public boolean processPayment() {
        if (paymentStrategy != null) {
            paymentStrategy.pay(total);
            return true;
        } else {
            System.out.println("Please choose a payment mode first");
            return false;
        }
    }

    public abstract String getType();

    // Getters and Setters
    public int getOrderId() {
        return orderId;
    }

    public void setUser(User u) {
        user = u;
    }

    public User getUser() {
        return user;
    }

    public void setRestaurant(Restaurants r) {
        restaurant = r;
    }

    public Restaurants getRestaurant() {
        return restaurant;
    }

    public void setItems(List<MenuItems> its) {
        items = its;
        total = 0;
        for (MenuItems i : items) {
            total += i.getPrices();
        }
    }

    public List<MenuItems> getItems() {
        return items;
    }

    public void setPaymentStrategy(PaymentStrategy p) {
        paymentStrategy = p;
    }

    public void setScheduled(String s) {
        scheduled = s;
    }

    public String getScheduled() {
        return scheduled;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

}
