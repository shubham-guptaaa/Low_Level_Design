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



class SimpleWheatBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Return Simple Wheat Burger");
    }

}

class StandardWheatBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Return Standard Wheat Burger");
    }

}

class PremiumWheatBurger implements Burger{
    @Override
    public void prepare(){
        System.out.println("Return Premium Wheat Burger");
    }

}

interface BurgerFactoryMethod{
    Burger createBurgerMethod(String type);
}

class SinghBurger implements BurgerFactoryMethod{
    
    @Override
    public Burger createBurgerMethod(String type){
        if(type.equals("basic")) return new SimpleBurger();
        else if(type.equals("standard")) return new StandardBurger();
        return new PremiumBurger();
    }
}

class KingBurger implements BurgerFactoryMethod{

    @Override

    public Burger createBurgerMethod(String type){
        if(type.equals("basic")) return new SimpleWheatBurger();
        else if(type.equals("standard")) return new StandardWheatBurger();
        return new PremiumWheatBurger();
    }
}




public class factoryMethodDesign {
    public static void main(String[] args) {
        
        BurgerFactoryMethod burgerFactory1 = new SinghBurger();
        BurgerFactoryMethod burgerFactory2 = new KingBurger();

        Burger burger1 = burgerFactory1.createBurgerMethod("basic");
        Burger burger2 = burgerFactory2.createBurgerMethod("standard");

        burger1.prepare();
        burger2.prepare();

    }
}
