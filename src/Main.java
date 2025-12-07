package src;

public class Main {
    public static void main(String[] args){
        System.out.println("Hello");

        Bar bar1 = new Bar("Хорошее заведение", 1000);
        Bar bar2 = new Bar("Отличное заведение");
        Buffet buffet1 = new Buffet("Хороший буфет", 500);
        Buffet buffet2 = new Buffet("Так себе буфет", 500);
        SwimmingPool swimmingPool1 = new SwimmingPool("Хороший бассейн", 100);
        SwimmingPool swimmingPool2 = new SwimmingPool("Нормальный бассейн", 100);
        HotelRoom hotelRoom1 = new HotelRoom(1, "Стандарт", "Занят");
        SuiteRoom suiteRoom1 = new SuiteRoom(101, "Люкс", "Занят", bar1);
        hotelRoom1.toFree();
        System.out.println(hotelRoom1.getStatus());
        hotelRoom1.finishCleaning();
        System.out.println(hotelRoom1.getStatus());
        hotelRoom1.Populate();
        System.out.println(hotelRoom1.getStatus());
        suiteRoom1.orderDinner();
        suiteRoom1.orderAtService();
        suiteRoom1.setService(bar2);
        suiteRoom1.orderAtService();
        suiteRoom1.setService(buffet1);
        suiteRoom1.orderAtService();
        suiteRoom1.setService(buffet2);
        suiteRoom1.orderAtService();
        suiteRoom1.setService(swimmingPool1);
        suiteRoom1.orderAtService();
        suiteRoom1.setService(swimmingPool2);
        suiteRoom1.orderAtService();
    }
}
