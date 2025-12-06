package src;

public class Manager extends Worker implements SetSalary, GetInfo {
    private String fio;
    private String post;
    private int salary;
    private int bonus;

    public Manager(String fio, String post, int salary, int bonus) {
        super(fio, post, salary);
        this.fio = fio;
        this.post = post;
        this.salary = salary;
        this.bonus = bonus;
    }
    public Manager(String fio, String post, int bonus) {
        super(fio, post, 15000);
        this.fio = fio;
        this.post = post;
        this.salary = 15000;
        this.bonus = bonus;
    }

    public void setBonus(int bonus) {
        this.bonus = bonus;
    }

    public int getBonus() {
        return bonus;
    }

    public void setSalary(int salary) {
        if (salary >=15000){
            this.salary = salary;
        }
        else {
            System.out.println("Нельзя делать зп меньше 15000 темболее менеджеру");
        }
    }
    public void plusSalary(int percent){
        this.salary = (int) (salary * (percent/100));
    }

    @Override
    public int getTotalAmount() {
        return salary + bonus;
    }

    public void getPublicInfo(){
        System.out.println(this.fio + " - " + this.post + " - " + "[скрыто]");
    }
    public void getPrivateInfo(){
        System.out.println(this.fio + " - " + this.post + " - " + getTotalAmount());
    }

}
