public class AdoptionApplication {
    private User applicant;
    private Pet selectedPet;
    private String homeType;
    private boolean previousPetExperience;

    public AdoptionApplication(User applicant, Pet selectedPet, String homeType,
                               boolean previousPetExperience) {
        this.applicant = applicant;
        this.selectedPet = selectedPet;
        this.homeType = homeType;
        this.previousPetExperience = previousPetExperience;
    }

    public void displayConfirmation() {
        System.out.println("\n--- ADOPTION APPLICATION CONFIRMATION ---");
        System.out.println("Applicant: " + applicant.getName());
        System.out.println("Age: " + applicant.getAge());
        System.out.println("Email: " + applicant.getEmail());
        System.out.println("Phone: " + applicant.getPhone());
        System.out.println("Selected pet: " + selectedPet.getName() + " (" + selectedPet.getBreed() + ")");
        System.out.println("Home type: " + homeType);
        System.out.println("Previous pet experience: " + (previousPetExperience ? "Yes" : "No"));
        System.out.println("\nDemo application displayed successfully. It is not saved permanently.");
    }
}
