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

interface GarlicBread{
    void prepare();
}

class SimpleGarlicBread implements GarlicBread{
    @Override
    public void prepare(){
        System.out.println("Return Simple GarlicBread");
    }

}

class StandardGarlicBread implements GarlicBread{
    @Override
    public void prepare(){
        System.out.println("Return Standard GarlicBread");
    }

}

class PremiumGarlicBread implements GarlicBread{
    @Override
    public void prepare(){
        System.out.println("Return Premium GarlicBread");
    }

}



class SimpleWheatGarlicBread implements GarlicBread{
    @Override
    public void prepare(){
        System.out.println("Return Simple Wheat GarlicBread");
    }

}

class StandardWheatGarlicBread implements GarlicBread{
    @Override
    public void prepare(){
        System.out.println("Return Standard Wheat GarlicBread");
    }

}

class PremiumWheatGarlicBread implements GarlicBread{
    @Override
    public void prepare(){
        System.out.println("Return Premium Wheat GarlicBread");
    }

}



interface AbstractBurgerFactoryMethod{
    Burger createBurgerMethod(String type);
    GarlicBread createGarlicBreadMethod(String type);
}

class AbstractSinghBurger implements AbstractBurgerFactoryMethod{
    
    @Override
    public Burger createBurgerMethod(String type){
        if(type.equals("basic")) return new SimpleBurger();
        else if(type.equals("standard")) return new StandardBurger();
        return new PremiumBurger();
    }

    @Override
    public GarlicBread createGarlicBreadMethod(String type){
        if(type.equals("basic")) return new SimpleGarlicBread();
        else if(type.equals("standard")) return new StandardGarlicBread ();
        return new PremiumGarlicBread();
    }
}

class AbstractKingBurger implements AbstractBurgerFactoryMethod{

    @Override

    public Burger createBurgerMethod(String type){
        if(type.equals("basic")) return new SimpleWheatBurger();
        else if(type.equals("standard")) return new StandardWheatBurger();
        return new PremiumWheatBurger();
    }

    @Override
    public GarlicBread createGarlicBreadMethod(String type){
        if(type.equals("basic")) return new SimpleWheatGarlicBread();
        else if(type.equals("standard")) return new StandardWheatGarlicBread();
        return new PremiumWheatGarlicBread();
    }
}

public class abstractMethodDesign {
    
    public static void main(String[] args) {
        AbstractBurgerFactoryMethod  burgerFactoryMethod1 = new AbstractKingBurger();
        AbstractBurgerFactoryMethod burgerFactoryMethod2 = new AbstractSinghBurger();

        Burger burger1 = burgerFactoryMethod1.createBurgerMethod("premium");
        Burger burger2 = burgerFactoryMethod2.createBurgerMethod("basic");
        burger1.prepare();
        burger2.prepare();

        GarlicBread bread1 = burgerFactoryMethod1.createGarlicBreadMethod("standard");
        GarlicBread bread2 = burgerFactoryMethod2.createGarlicBreadMethod("basic");
        bread1.prepare();
        bread2.prepare();
    }
}
