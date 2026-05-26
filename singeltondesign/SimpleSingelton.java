package singeltondesign;

public class SimpleSingelton {

    private static SimpleSingelton instance = null;

    private SimpleSingelton() {
        System.out.println("This is a simple singelton");
    }

    public static SimpleSingelton getInstance(){
        if(instance==null)
        return new SimpleSingelton();
        return instance;
    }

    
    public static void main(String[] args) {
        
        SimpleSingelton s1 = SimpleSingelton.getInstance();
        SimpleSingelton s2 = SimpleSingelton.getInstance();

        System.out.println(s1==s2);
    }
}
