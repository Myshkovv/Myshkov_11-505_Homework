package src;

public class MidlWorker extends Worker implements SetSalary, GetInfo {
    private String fio;
    private String post;
    private int salary;

    public MidlWorker(String fio, String post, int salary) {
        super(fio, post, salary);//почемуто вот этот супер не работает
        this.fio = fio;
        this.post = post;
        this.salary = salary;
    }
    public MidlWorker(String fio, String post) {
        super(fio, post, 15000);
        this.fio = fio;
        this.post = post;
        this.salary = 15000;
    }

    @Override
    public int getTotalAmount() {
        return salary;
    }

    public void setSalary(int salary) {
        if (salary >=15000){
            this.salary = salary;
        }
        else {
            System.out.println("Нельзя делать зп меньше 15000");
        }
    }

    public void plusSalary(int percent){
        this.salary = (int) (salary * (percent/100));
    }

    public void getPublicInfo(){
        System.out.println(this.fio + " - " + this.post + " - " + "[скрыто]");
    }
    public void getPrivateInfo(){
        System.out.println(this.fio + " - " + this.post + " - " + getTotalAmount());
    }

}
