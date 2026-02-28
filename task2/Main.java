package assesment.task2;

public class Main {
    public static void main(String[] args) {
        Developer d = new Developer("Arjun", 201);
        Tester t = new Tester("Meena", 202);

        d.work();
        t.work();
    }
}