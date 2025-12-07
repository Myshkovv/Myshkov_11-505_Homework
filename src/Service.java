package src;

public abstract class Service implements CheckThePrice{
    private String name;
    private int price;

    public abstract void order();

    public Service(String name, int price){
        this.name = name;
        this.price = price;
    }
    public Service(String name){
        this.name = name;
        this.price = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
