package Lesson13_OOP.OpenClose;

public class NotSMS implements NotService {

    @Override
    public void send(String message) {
        System.out.println("Отправлено через sms");
    }
}
