package assesment.task1;

class SoftSkillTrainee extends Trainee {
    int sessionsAttended;

    SoftSkillTrainee(String id, String name, int sessionsAttended) {
        super(id, name, "Soft Skill");
        this.sessionsAttended = sessionsAttended;
    }

    double calculateProgressScore() {
        return sessionsAttended * 8;
    }
}