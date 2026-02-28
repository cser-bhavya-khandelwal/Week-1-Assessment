package assesment.task3;

public class MobilePhone {

    private int battery;   

    public MobilePhone(int battery) {
        this.battery = battery;
    }

    public void charge(int amount) {
        battery += amount;
        if (battery > 100) {
            battery = 100;
        }
    }

    public void use(int amount) {
        battery -= amount;
        if (battery < 0) {
            battery = 0;
        }
    }

    public void displayBattery() {
        System.out.println("Battery Level: " + battery + "%");
    }
}