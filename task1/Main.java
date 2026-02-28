package assesment.task1;
import java.util.*;
public class Main {
    public static void main(String[] args) {

        List<Trainee> list = new ArrayList<>();

        list.add(new TechnicalTrainee("T01", "Amit", 12));
        list.add(new SoftSkillTrainee("T02", "Neha", 15));
        list.add(new TechnicalTrainee("T03", "Rohit", 9));
        list.add(new SoftSkillTrainee("T04", "Sneha", 20));

        TrainingReport report = new TrainingReport(list);
        report.generateReport();
    }
}