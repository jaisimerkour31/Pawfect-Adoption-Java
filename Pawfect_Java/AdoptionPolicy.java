public class AdoptionPolicy {
    public boolean isEligibleByAge(int age) {
        return age >= 18;
    }

    public void displayPolicy() {
        System.out.println("\n--- BASIC ADOPTION GUIDELINES ---");
        System.out.println("1. Applicants should be at least 18 years old.");
        System.out.println("2. The adopter should be able to provide food and care.");
        System.out.println("3. The home should be safe and suitable for the selected pet.");
        System.out.println("4. Previous pet experience is helpful but not compulsory.");
        System.out.println("5. Final approval should be completed by the shelter.");
    }
}
