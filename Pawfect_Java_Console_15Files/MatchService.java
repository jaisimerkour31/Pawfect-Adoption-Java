import java.util.Scanner;

public class MatchService {
    private PetManager petManager;
    private Scanner sc;

    public MatchService(PetManager petManager, Scanner sc) {
        this.petManager = petManager;
        this.sc = sc;
    }

    public void findMatch() {
        System.out.println("\n--- FIND YOUR PERFECT MATCH ---");
        System.out.println("1. Dog\n2. Cat\n3. Rabbit");
        System.out.print("Which pet would you like? ");
        int typeChoice = InputHelper.readInt(sc);
        String type;
        if (typeChoice == 1) type = "Dog";
        else if (typeChoice == 2) type = "Cat";
        else if (typeChoice == 3) type = "Rabbit";
        else { System.out.println("Invalid choice."); return; }

        System.out.println("\nActivity level: 1. Low  2. Medium  3. High");
        System.out.print("Enter choice: ");
        int activity = InputHelper.readInt(sc);
        if (activity < 1 || activity > 3) { System.out.println("Invalid choice."); return; }

        System.out.println("\nDaily time: 1. Less than 1 hour  2. 1-3 hours  3. More than 3 hours");
        System.out.print("Enter choice: ");
        int time = InputHelper.readInt(sc);
        if (time < 1 || time > 3) { System.out.println("Invalid choice."); return; }

        System.out.println("\nHave you owned a pet before? 1. Yes  2. No");
        System.out.print("Enter choice: ");
        int experience = InputHelper.readInt(sc);
        if (experience < 1 || experience > 2) { System.out.println("Invalid choice."); return; }

        String suggested = type.equals("Dog") ? (activity == 3 ? "Bruno" : "Bella")
                : type.equals("Cat") ? (activity == 1 ? "Luna" : "Milo")
                : (activity == 1 ? "Hazel" : "Snowy");

        for (int i = 0; i < petManager.getPetCount(); i++) {
            Pet p = petManager.getPet(i);
            if (p.getName().equals(suggested)) {
                System.out.println("\nYour suggested companion is:");
                p.displayDetails();
                break;
            }
        }
        System.out.println("\nThis is a sample matching suggestion based on your answers.");
    }
}
