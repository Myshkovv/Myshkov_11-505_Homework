package Lesson13_OOP.OpenClose;

public class NotServic {
    public void sendNot(String type){
        if (type.equals("mail")){
            System.out.println("Отправлено в письмо на почту");
        } else if(type.equals("sms")){
            System.out.println("Отправлено через смс");
        }
        //фууу это не правильно
    }
}
