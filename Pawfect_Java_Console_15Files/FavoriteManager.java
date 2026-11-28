import java.util.ArrayList;

public class FavoriteManager {
    private ArrayList<Pet> favorites = new ArrayList<>();

    public void addFavorite(Pet pet) {
        if (pet == null) return;
        if (!favorites.contains(pet)) {
            favorites.add(pet);
            System.out.println(pet.getName() + " added to favorites.");
        } else {
            System.out.println(pet.getName() + " is already in favorites.");
        }
    }

    public void removeFavorite(Pet pet) {
        if (favorites.remove(pet)) System.out.println(pet.getName() + " removed from favorites.");
        else System.out.println("This pet is not in your favorites.");
    }

    public void showFavorites() {
        System.out.println("\n--- YOUR FAVORITE PETS ---");
        if (favorites.isEmpty()) {
            System.out.println("No favorite pets added yet.");
            return;
        }
        for (int i = 0; i < favorites.size(); i++) {
            Pet pet = favorites.get(i);
            System.out.println((i + 1) + ". " + pet.getName() + " | " + pet.getType()
                    + " | " + pet.getBreed());
        }
    }

    public int getFavoriteCount() { 
        return favorites.size(); 
    }
}
