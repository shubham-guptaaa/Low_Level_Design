public class User {
    private int userId;
    private String userName;
    private String address;
    private final Cart cart;

    public User(int userId, String userName, String address, Cart cart){
        this.userId = userId;
        this.userName = userName;
        this.address = address;
        this.cart = new Cart();
    }

    public int getUserId(){
        return userId;
    }

    public void setUserId(int id){
        userId = id;
    }

    public String getUserName(){
        return userName;
    }

    public void setUserName(String uName){
        userName = uName;
    }

    public String getAddress(){
        return address;
    }

    public void setAddress(String addr){
        address = addr;
    }

    public Cart getCart(){
        return cart;
    }
}
