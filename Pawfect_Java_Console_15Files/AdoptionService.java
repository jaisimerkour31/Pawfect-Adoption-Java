import java.util.Scanner;

public class AdoptionService {
    private PetManager petManager;
    private Scanner sc;
    private ApplicationHistory history;
    private AdoptionPolicy policy = new AdoptionPolicy();

    public AdoptionService(PetManager petManager, Scanner sc, ApplicationHistory history) {
        this.petManager = petManager;
        this.sc = sc;
        this.history = history;
    }

    public void applyForAdoption() {
        System.out.println("\n--- ADOPTION FORM ---");
        String name = InputHelper.readText(sc, "Enter your full name: ");
        System.out.print("Enter your age: ");
        int age = InputHelper.readInt(sc);
        if (!policy.isEligibleByAge(age)) {
            System.out.println("Applicants must be at least 18 years old.");
            return;
        }

        String email = InputHelper.readText(sc, "Enter your email: ");
        while (!ContactValidator.isValidEmail(email)) {
            System.out.println("Please enter a valid email address.");
            email = InputHelper.readText(sc, "Enter your email: ");
        }
        String phone = InputHelper.readText(sc, "Enter your phone number: ");
        while (!ContactValidator.isValidPhone(phone)) {
            System.out.println("Please enter a valid phone number (10 to 13 digits).");
            phone = InputHelper.readText(sc, "Enter your phone number: ");
        }

        petManager.browsePets();
        System.out.print("Enter pet number you want to adopt: ");
        Pet selectedPet = petManager.getPet(InputHelper.readInt(sc) - 1);
        if (selectedPet == null) {
            System.out.println("Invalid pet number. Application cancelled.");
            return;
        }

        System.out.println("\nHome type: 1. Apartment  2. Independent House  3. Villa  4. Farmhouse");
        System.out.print("Enter choice: ");
        int homeChoice = InputHelper.readInt(sc);
        String home;
        switch (homeChoice) {
            case 1: home = "Apartment"; break;
            case 2: home = "Independent House"; break;
            case 3: home = "Villa"; break;
            case 4: home = "Farmhouse"; break;
            default: System.out.println("Invalid home type."); return;
        }

        System.out.println("Have you owned a pet before? 1. Yes  2. No");
        System.out.print("Enter choice: ");
        int experience = InputHelper.readInt(sc);
        if (experience != 1 && experience != 2) {
            System.out.println("Invalid choice."); return;
        }

        User applicant = new User(name, age, email, phone);
        AdoptionApplication application = new AdoptionApplication(
                applicant, selectedPet, home, experience == 1);
        application.displayConfirmation();
        history.addApplication(applicant.getName(), selectedPet.getName());
    }
}
