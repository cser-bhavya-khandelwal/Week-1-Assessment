package assesment.task1;

class TechnicalTrainee extends Trainee {
    int modulesCompleted;

    TechnicalTrainee(String id, String name, int modulesCompleted) {
        super(id, name, "Technical");
        this.modulesCompleted = modulesCompleted;
    }

    double calculateProgressScore() {
        return modulesCompleted * 10;
    }
}
