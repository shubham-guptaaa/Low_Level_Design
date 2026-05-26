
class MenuItems{

    private String code;
    private String name;
    private double prices;

    public MenuItems(String code, String name, double prices){
        this.code = code;
        this.name = name;
        this.prices = prices;
    }

    public String getCode(){
        return code;
    }

    public void setCode(String c){
        code = c;
    }

    public String getName(){
        return name;
    }

    public void setName(String n){
        name = n;
    }

    public double getPrices(){
        return prices;
    }

    public void setPrices(int p){
        prices = p;
    }

}