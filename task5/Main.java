package assesment.task5;

public class Main {
    public static void main(String[] args) {

        Subscription s = new Subscription();

        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        s.calculateRevenue(tier, addons, yearly, referrals);
    }
}