package singeltondesign;
class NoSingelton{

    public NoSingelton() {
        System.out.println("There is no singelton");
    }
    public static void main(String[] args){

        NoSingelton s1 = new NoSingelton();
        NoSingelton s2 = new NoSingelton();

        System.out.println(s1==s2);

    }
}