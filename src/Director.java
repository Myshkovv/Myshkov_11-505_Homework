package src;

public class Director extends Worker implements SetSalary, GetInfo {
    private String fio;
    private String post;
    private int salary;
    private int prize;
    private int departmentEarnings;
    private double salaryFromProfit;

    public Director(String fio, String post, int salary, int prize, int departmentEarnings, double SalaryFromProfit) {
        super(fio, post, salary);
        this.fio = fio;
        this.post = post;
        this.salary = salary;
        this.prize = prize;
        this.departmentEarnings = departmentEarnings;
        this.salaryFromProfit = SalaryFromProfit;
    }
    public Director(String fio, String post, int prize, int departmentEarnings, double SalaryFromProfit) {
        super(fio, post, 15000);
        this.fio = fio;
        this.post = post;
        this.salary = 15000;
        this.prize = prize;
        this.departmentEarnings = departmentEarnings;
        this.salaryFromProfit = SalaryFromProfit;
    }
    public void setSalary(int salary) {
        if (salary >=15000){
            this.salary = salary;
        }
        else {
            System.out.println("Нельзя делать зп меньше 15000 ТЕМБОЛЕЕ ДИРЕКТОРУ ВЫ ЧТО");
        }
    }
    public void plusSalary(int percent){
        this.salary = (int) (salary * (percent/100));
    }

    @Override
    public int getTotalAmount() {
        return (int) (salary + prize + (departmentEarnings * (salaryFromProfit / 100)));
    }

    public void getPublicInfo(){
        System.out.println(this.fio + " - " + this.post + " - " + "[скрыто]");
    }
    public void getPrivateInfo(){
        System.out.println(this.fio + " - " + this.post + " - " + getTotalAmount());
    }

    public int getDepartmentEarnings() {
        return departmentEarnings;
    }

    public void setDepartmentEarnings(int departmentEarnings) {
        this.departmentEarnings = departmentEarnings;
    }

    public double getSalaryFromProfit() {
        return salaryFromProfit;
    }

    public void setSalaryFromProfit(double salaryFromProfit) {
        this.salaryFromProfit = salaryFromProfit;
    }

    public void setPrize(String post) {
        this.post = post;
    }

    public int getPrize() {
        return salary;
    }
}
