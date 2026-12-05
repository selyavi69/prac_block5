package practice24.task2;

public class Client {
    private Chair chair;

    public void sit(Chair chair) {
        setChair(chair);
        sit();
    }

    public void sit() {
        if (chair == null) throw new IllegalStateException("Стул не выбран.");
        System.out.println("Клиент сел на стул: " + chair.getClass().getSimpleName());
    }

    public void setChair(Chair chair) { this.chair = chair; }
    public Chair getChair() { return chair; }
}
