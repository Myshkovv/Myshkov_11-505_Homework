package src;

public class Main {
    public static void main(String[] args){

        MidlWorker cliner = new MidlWorker("Иванов Иван Иванович", "уборщик", 16000);
        Manager manager = new Manager("Маринова Мария Мироновна", "менеджер", 25000, 20000);
        Director boss = new Director("Яковлев Яков Яковлевич", "Директор дипортамента по оброботке качества продукции северного корпуса третьего продуктового производства города Тула", 200000, 400000, 50000000, 2);
        //cетеры гетеры тож работают

        cliner.getPrivateInfo();
        manager.getPrivateInfo();//Есть разница в подсчете зп у них это полиморфизм
        boss.getPrivateInfo();

    }
}
