package src;

public abstract class Worker {
    private String fio;
    private String post;
    private int salary;

    public Worker(String fio, String post, int salary){
        this.fio = fio;
        this.post = post;
        this.salary = salary;
    }
    public Worker(String fio, String post){
        this.fio = fio;
        this.post = post;
        this.salary = 15000;
    }
    public String getFio() {
        return fio;
    }

    public void setFio(String fio) {
        this.fio = fio;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public int getSalary() {
        return salary;
    }



    public void setSalary(int salary) {
    }
    public void plusSalary(int percent){
    }
    public abstract int getTotalAmount();
}
