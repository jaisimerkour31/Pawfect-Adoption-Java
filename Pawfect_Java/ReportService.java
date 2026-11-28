public class ReportService {
    private PetManager petManager;
    private FavoriteManager favoriteManager;
    private ApplicationHistory history;

    public ReportService(PetManager petManager, FavoriteManager favoriteManager,
                         ApplicationHistory history) {
        this.petManager = petManager;
        this.favoriteManager = favoriteManager;
        this.history = history;
    }

    public void displaySummary() {
        System.out.println("\n--- PAWFECT PROJECT SUMMARY ---");
        System.out.println("Available pets: " + petManager.getPetCount());
        System.out.println("Favorite pets: " + favoriteManager.getFavoriteCount());
        System.out.println("Applications this session: " + history.getApplicationCount());
        System.out.println("Pet categories: Dogs, Cats and Rabbits");
    }
}
