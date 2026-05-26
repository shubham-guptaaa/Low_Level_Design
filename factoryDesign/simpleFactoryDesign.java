package factoryDesign;

interface Burger{
    void prepare();
}

class SimpleBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Return Simple Burger");
    }

}

class StandardBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Return Standard Burger");
    }

}

class PremiumBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Return Premium Burger");
    }

}

class BurgerFactory{
    Burger creeatBurger(String type){
        if(type.equals("basic")) return new SimpleBurger();
        else if(type.equals("standard")) return new StandardBurger();
        return new PremiumBurger();
    }
}



public class simpleFactoryDesign {
    public static void main(String[] args){

        BurgerFactory burgerFactory = new BurgerFactory();
        Burger burger = burgerFactory.creeatBurger("premium");
        burger.prepare();
    }
}
