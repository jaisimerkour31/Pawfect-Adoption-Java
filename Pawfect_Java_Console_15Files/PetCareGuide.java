public class PetCareGuide {
    public void showGuide(String type) {
        System.out.println("\n--- BASIC " + type.toUpperCase() + " CARE GUIDE ---");
        if (type.equalsIgnoreCase("Dog")) {
            System.out.println("- Provide daily walks, exercise and fresh water.");
            System.out.println("- Keep vaccinations and regular health checks up to date.");
            System.out.println("- Give training, attention and a safe resting space.");
        } else if (type.equalsIgnoreCase("Cat")) {
            System.out.println("- Provide clean litter, fresh water and balanced food.");
            System.out.println("- Keep the cat's resting area clean and comfortable.");
            System.out.println("- Arrange regular veterinary check-ups.");
        } else if (type.equalsIgnoreCase("Rabbit")) {
            System.out.println("- Provide hay, fresh water and suitable leafy greens.");
            System.out.println("- Give a clean, spacious and safe enclosure.");
            System.out.println("- Handle gently and arrange veterinary care.");
        } else {
            System.out.println("Choose Dog, Cat or Rabbit for a care guide.");
        }
    }

    public void showAllGuides() {
        showGuide("Dog");
        showGuide("Cat");
        showGuide("Rabbit");
    }
}
