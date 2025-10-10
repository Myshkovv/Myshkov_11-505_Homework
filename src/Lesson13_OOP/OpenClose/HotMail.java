package Lesson13_OOP.OpenClose;

public class HotMail implements NotService {

    @Override
    public void send(String message) {
        System.out.println("Отправлено через мейл");
    }
}
