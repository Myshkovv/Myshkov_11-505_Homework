package src;

public class Buffet extends Service implements CheckThePrice {

    public Buffet(String name, int price) {
        super(name, price);
    }

    public Buffet(String name) {
        super(name);
    }

    @Override
    public void order() {
        if (getPrice() == 0){
            System.out.println("Куплен пропуск к шведскому это бесплатно");
        }
        else {
            System.out.println("Куплен пропуск к шведскому столу с вас " + getPrice());
        }
    }

    @Override
    public void checkThePrice() {
        if (getPrice() == 0){
            System.out.println(getName() +  "бесплатно");
        }
        else {
            System.out.println(getName() +  " стоит " + getPrice());
        }
    }

}
