package src;

public class SuiteRoom extends HotelRoom implements PrintActionMessage {
    private Service service;

    public SuiteRoom(int number, String category, String status, Service service) {
        super(number, "Люкс", status);
        this.service = service;
    }

    public void orderDinner(){
        if (getStatus().equals("Занят")){
            System.out.println("Номер " + getNumber() + " заказал ужин");
        }
        else {
            System.out.println("Номер " + getNumber() + " не занят, ужин заказать невозможно");
        }
    }

    public void setService(Service service){
        this.service = service;
    }

    public void orderAtService(){
        printActionMessage();
        service.order();
    }

    @Override
    public void printActionMessage() {
        System.out.println("Номер " + getNumber() + " сделано следующее действие: ");
    }


}
