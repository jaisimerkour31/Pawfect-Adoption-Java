import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PetManager petManager = new PetManager();
        FavoriteManager favoriteManager = new FavoriteManager();
        ApplicationHistory history = new ApplicationHistory();

        MatchService matchService = new MatchService(petManager, sc);
        AdoptionService adoptionService = new AdoptionService(petManager, sc, history);
        ShelterInfo shelterInfo = new ShelterInfo();
        PetCareGuide careGuide = new PetCareGuide();
        AdoptionPolicy adoptionPolicy = new AdoptionPolicy();
        ReportService reportService = new ReportService(petManager, favoriteManager, history);

        int choice;
        do {
            System.out.println("\n====================================");
            System.out.println("       PAWFECT - PET ADOPTION");
            System.out.println("====================================");
            System.out.println("1. Browse All Pets");
            System.out.println("2. Search Pet by Name");
            System.out.println("3. Filter Pets by Category");
            System.out.println("4. View Pet Details");
            System.out.println("5. Find Your Perfect Match");
            System.out.println("6. Apply for Adoption");
            System.out.println("7. Add a Pet to Favorites");
            System.out.println("8. View Favorite Pets");
            System.out.println("9. View Pet Care Guides");
            System.out.println("10. Shelter Information and Adoption Steps");
            System.out.println("11. View Adoption Guidelines");
            System.out.println("12. View Project Summary");
            System.out.println("13. View Application History");
            System.out.println("14. Exit");
            System.out.print("Enter your choice: ");
            choice = InputHelper.readInt(sc);

            switch (choice) {
                case 1:
                    petManager.browsePets();
                    break;
                case 2:
                    petManager.searchPet(sc);
                    break;
                case 3:
                    petManager.filterPets(sc);
                    break;
                case 4:
                    petManager.viewPetDetails(sc);
                    break;
                case 5:
                    matchService.findMatch();
                    break;
                case 6:
                    adoptionService.applyForAdoption();
                    break;
                case 7:
                    petManager.browsePets();
                    System.out.print("Enter pet number to add to favorites: ");
                    Pet selected = petManager.getPet(InputHelper.readInt(sc) - 1);
                    if (selected == null) System.out.println("Invalid pet number.");
                    else favoriteManager.addFavorite(selected);
                    break;
                case 8:
                    favoriteManager.showFavorites();
                    break;
                case 9:
                    careGuide.showAllGuides();
                    break;
                case 10:
                    shelterInfo.displayInformation();
                    shelterInfo.displayAdoptionSteps();
                    break;
                case 11:
                    adoptionPolicy.displayPolicy();
                    break;
                case 12:
                    reportService.displaySummary();
                    break;
                case 13:
                    history.displayHistory();
                    break;
                case 14:
                    System.out.println("Thank you for using Pawfect!");
                    break;
                default:
                    System.out.println("Invalid choice. Enter 1 to 14.");
            }
        } while (choice != 14);

        sc.close();
    }
}
