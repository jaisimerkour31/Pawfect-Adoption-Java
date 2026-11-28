public class Pet {
    private String name, type, breed, age, gender, location, personality, energy, description;

    public Pet(String name, String type, String breed, String age, String gender,
               String location, String personality, String energy, String description) {
        this.name = name;
        this.type = type;
        this.breed = breed;
        this.age = age;
        this.gender = gender;
        this.location = location;
        this.personality = personality;
        this.energy = energy;
        this.description = description;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public String getBreed() { return breed; }
    public String getEnergy() { return energy; }
    public String getLocation() { return location; }

    public void displayDetails() {
        System.out.println("\nName: " + name);
        System.out.println("Type: " + type);
        System.out.println("Breed: " + breed);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Location: " + location);
        System.out.println("Personality: " + personality);
        System.out.println("Energy Level: " + energy);
        System.out.println("About: " + description);
    }
}
