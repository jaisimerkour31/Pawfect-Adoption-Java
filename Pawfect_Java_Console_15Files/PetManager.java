import java.util.ArrayList;
import java.util.Scanner;

public class PetManager {
    private ArrayList<Pet> pets = new ArrayList<>();

    public PetManager() {
        pets.add(new Pet("Bruno", "Dog", "Golden Retriever", "2 Years", "Male", "Chandigarh", "Friendly & Playful", "High", "Loves playing fetch and spending time with people."));
        pets.add(new Pet("Max", "Dog", "Labrador", "1.5 Years", "Male", "Mohali", "Active & Loving", "High", "Enjoys outdoor activities and learning tricks."));
        pets.add(new Pet("Bella", "Dog", "German Shepherd", "3 Years", "Female", "Patiala", "Loyal & Smart", "High", "Intelligent, loyal and enjoys family activities."));
        pets.add(new Pet("Luna", "Cat", "Persian", "2 Years", "Female", "Chandigarh", "Calm & Affectionate", "Low", "Enjoys sunny places and a peaceful home."));
        pets.add(new Pet("Milo", "Cat", "Siamese", "1 Year", "Male", "Mohali", "Curious & Playful", "Medium", "Enjoys toys, climbing and greeting people."));
        pets.add(new Pet("Coco", "Cat", "British Shorthair", "2.5 Years", "Female", "Patiala", "Gentle & Quiet", "Low", "Calm and independent."));
        pets.add(new Pet("Snowy", "Rabbit", "Holland Lop", "1 Year", "Male", "Chandigarh", "Cute & Friendly", "Medium", "Loves hopping and fresh greens."));
        pets.add(new Pet("Oreo", "Rabbit", "Netherland Dwarf", "8 Months", "Female", "Mohali", "Playful & Sweet", "Medium", "Curious and enjoys fresh greens."));
        pets.add(new Pet("Hazel", "Rabbit", "Lionhead", "1.5 Years", "Female", "Patiala", "Gentle & Calm", "Low", "Enjoys gentle petting and relaxing."));
    }

    public int getPetCount() { 
        return pets.size(); 
    }

    public Pet getPet(int index) {
        if (index < 0 || index >= pets.size()) return null;
        return pets.get(index);
    }

    public void browsePets() {
        System.out.println("\n--- ALL AVAILABLE PETS ---");
        for (int i = 0; i < pets.size(); i++) {
            Pet p = pets.get(i);
            System.out.println((i + 1) + ". " + p.getName() + " | " + p.getType()
                    + " | " + p.getBreed() + " | " + p.getLocation());
        }
    }

    public void searchPet(Scanner sc) {
        String name = InputHelper.readText(sc, "Enter pet name: ");
        for (Pet p : pets) {
            if (p.getName().equalsIgnoreCase(name)) {
                p.displayDetails();
                return;
            }
        }
        System.out.println("No pet found with this name.");
    }

    public void filterPets(Scanner sc) {
        System.out.println("\n1. Dog\n2. Cat\n3. Rabbit");
        int choice = InputHelper.readInt(sc);
        String type;
        if (choice == 1) type = "Dog";
        else if (choice == 2) type = "Cat";
        else if (choice == 3) type = "Rabbit";
        else { System.out.println("Invalid category."); return; }

        System.out.println("\n--- " + type.toUpperCase() + "S ---");
        for (Pet p : pets) {
            if (p.getType().equals(type))
                System.out.println(p.getName() + " | " + p.getBreed() + " | " + p.getLocation());
        }
    }

    public void viewPetDetails(Scanner sc) {
        browsePets();
        System.out.print("Enter pet number: ");
        Pet p = getPet(InputHelper.readInt(sc) - 1);
        if (p == null) System.out.println("Invalid pet number.");
        else p.displayDetails();
    }
}
