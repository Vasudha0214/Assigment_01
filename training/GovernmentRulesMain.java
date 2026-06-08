package training;

class GovernmentRules {

    final int MAX_WORKING_HOURS = 8;

    void display() {
        System.out.println("Max Working Hours: " + MAX_WORKING_HOURS);
    }
}

public class GovernmentRulesMain {

    public static void main(String[] args) {

        GovernmentRules g = new GovernmentRules();

        g.display();

        
    }
}