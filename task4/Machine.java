package assesment.task4;

public class Machine {

    private int machineId;
    private String machineType;

    private static int count = 0;

   
    static {
        System.out.println("Factory Monitoring System Started");
    }

    // Instance Initializer Block
    {
        System.out.println("Machine Object Created");
    }

    // Constructor
    public Machine(int machineId, String machineType) {
        this.machineId = machineId;
        this.machineType = machineType;
        count++;
    }

   
    public void display() {
        System.out.println(machineId + " " + machineType);
    }

    public static int getCount() {
        return count;
    }
}