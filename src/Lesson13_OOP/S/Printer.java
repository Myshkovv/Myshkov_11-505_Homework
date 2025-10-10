package Lesson13_OOP.S;

public class Printer implements PrinterService {
    @Override
    public void print(Order objectToPrint){
            System.out.println(objectToPrint.getProduct());
    }
}
