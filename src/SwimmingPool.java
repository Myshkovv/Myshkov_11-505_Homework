package src;

public class SwimmingPool extends Service implements CheckThePrice{

    public SwimmingPool(String name, int price) {
        super(name, price);
    }
    public SwimmingPool(String name) {
        super(name);
    }

    @Override
    public void order() {
        if (getPrice() == 0){
            System.out.println("Получен проход в бассейн это бесплатно");
        }
        System.out.println("Получен проход в бассейн с вас " + getPrice());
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
