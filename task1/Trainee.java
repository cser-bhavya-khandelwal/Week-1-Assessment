package assesment.task1;

abstract class Trainee {
    String id;
    String name;
    String trainingType;

    Trainee(String id, String name, String trainingType) {
        this.id = id;
        this.name = name;
        this.trainingType = trainingType;
    }

    abstract double calculateProgressScore();

    void displayDetails() {
        System.out.println(id + " - " + name + " - " + trainingType);
    }
}
