package Lesson13_OOP.OpenClose;

public class NotTelegram implements NotService {

    @Override
    public void send(String message) {
        System.out.println("Отправлено через телеграмм");
    }
}
