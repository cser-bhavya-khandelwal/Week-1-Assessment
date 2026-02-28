package assesment.task2;

public class Tester extends Employee {

    public Tester(String name, int id) {
        super(name, id);
    }

    @Override
    public void work() {   // ✅ must be public
        System.out.println(getName() + " (ID " + getId() + ") is testing software");
    }
}