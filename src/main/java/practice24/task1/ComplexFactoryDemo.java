package practice24.task1;

public class ComplexFactoryDemo {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();
        Complex zero = factory.createComplex();
        Complex number = factory.CreateComplex(3, 4);
        System.out.println("Комплексное число по умолчанию: " + zero);
        System.out.println("Созданное комплексное число: " + number);
    }
}
