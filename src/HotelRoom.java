package src;

import java.util.Objects;

public class HotelRoom {
    private int number;
    private String category;
    private String status;

    public HotelRoom(int number, String category, String status){
        this.number = number;
        this.category = category;
        this.status = status;
    }

    public void Populate (){
        if (status.equals("Cвободен")){
            status = "Занят";
        }
    }
    public void toFree(){
        if (status.equals("Занят")){
            status = "На уборке";
        }
    }
    public void finishCleaning(){
        if (status.equals("На уборке")){
            status = "Cвободен";
        }
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


}
