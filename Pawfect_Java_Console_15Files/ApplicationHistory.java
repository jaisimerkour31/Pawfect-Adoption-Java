import java.util.ArrayList;

public class ApplicationHistory {
    private ArrayList<String> applications = new ArrayList<>();

    public void addApplication(String applicantName, String petName) {
        applications.add(applicantName + " applied for " + petName);
    }

    public void displayHistory() {
        System.out.println("\n--- APPLICATION HISTORY (CURRENT SESSION) ---");
        if (applications.isEmpty()) {
            System.out.println("No applications submitted in this session.");
            return;
        }
        for (int i = 0; i < applications.size(); i++) {
            System.out.println((i + 1) + ". " + applications.get(i));
        }
    }

    public int getApplicationCount() { return applications.size(); }
}
