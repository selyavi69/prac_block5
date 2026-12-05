package practice24.task2;

public class ChairFactoryDemo {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();

        VictorianChair victorian = factory.createVictorianChair();
        client.sit(victorian);
        System.out.println("Возраст стула: " + victorian.getAge());

        MagicChair magic = factory.createMagicChair();
        client.sit(magic);
        magic.doMagic();

        FunctionalChair functional = factory.createFunctionalChair();
        client.sit(functional);
        System.out.println("Сумма: " + functional.sum(4, 5));
    }
}
