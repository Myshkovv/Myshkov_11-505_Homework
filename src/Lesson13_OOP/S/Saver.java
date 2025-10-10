package Lesson13_OOP.S;

public class Saver implements SaverService {
    @Override
    public void save(Order objectToSave){
        System.out.println(objectToSave.getProduct() + " сохранен");
    }


}
