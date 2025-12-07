package src;

public class Bar extends Service implements CheckThePrice{

    public Bar(String name, int price) {
        super(name, price);
    }
    public Bar(String name) {
        super(name);
    }

    @Override
    public void order() {
        if (getPrice() == 0){
            System.out.println("Заказан алгоголь в баре, за счет заведения!");
        }
        else {
            System.out.println("Заказан алгоголь в баре, с вас " + getPrice());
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
