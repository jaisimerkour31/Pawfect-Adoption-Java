PAWFECT - JAVA CONSOLE PET ADOPTION SYSTEM
15 JAVA SOURCE FILES

PROJECT OVERVIEW
Pawfect is a beginner-friendly Java console application that demonstrates a simple
pet adoption workflow. Users can browse pets, search and filter the catalogue,
view details, get a sample pet match, add favorites, read care information and
submit a demo adoption application.

HOW TO RUN
1. Extract this ZIP file.
2. Open the Pawfect_Java_Console_15Files folder in VS Code.
3. Open Terminal > New Terminal.
4. Compile all Java files:
      javac *.java
5. Run the application:
      java Main

MAIN MENU
1. Browse all pets
2. Search pet by name
3. Filter pets by category
4. View pet details
5. Find your perfect match
6. Apply for adoption
7. Add a pet to favorites
8. View favorite pets
9. View pet care guides
10. Shelter information and adoption steps
11. View adoption guidelines
12. View project summary
13. View application history
14. Exit

JAVA FILES AND THEIR PURPOSE

1. Main.java
   Starts the program, displays the menu and connects the different service classes.

2. Pet.java
   Represents one pet. Stores its details using private variables, a constructor,
   getter methods and a displayDetails() method.

3. PetManager.java
   Maintains the sample pet list using ArrayList. Supports browsing, searching,
   filtering and viewing pet details.

4. InputHelper.java
   Contains reusable methods for reading integer and text input from the user.

5. User.java
   Stores the applicant's name, age, email and phone number.

6. MatchService.java
   Asks the user about preferred pet type, activity level, available time and
   experience, then displays a sample matching suggestion.

7. AdoptionService.java
   Collects adoption form details, checks applicant age and contact information,
   selects a pet and creates an adoption application.

8. AdoptionApplication.java
   Stores the applicant, selected pet, home type and previous pet experience.
   Displays the application confirmation.

9. FavoriteManager.java
   Adds pets to a favorites list and displays saved favorites during the current run.

10. ShelterInfo.java
    Displays Pawfect's sample shelter information and the basic adoption steps.

11. PetCareGuide.java
    Displays basic care tips for dogs, cats and rabbits.

12. AdoptionPolicy.java
    Contains the minimum-age eligibility check and displays basic adoption guidelines.

13. ContactValidator.java
    Contains reusable checks for email format and phone number length.

14. ApplicationHistory.java
    Keeps a list of adoption applications submitted during the current program session.

15. ReportService.java
    Displays a small project summary: available pets, favorite pets and applications.

CONCEPTS USED
- Classes and objects
- Encapsulation using private data members
- Constructors and the this keyword
- Getter methods
- Methods and return types
- ArrayList
- Scanner for user input
- if-else and switch statements
- for loops and enhanced for loops
- Basic input validation
- Objects passed between classes

TEAM DIVISION SUGGESTION (3 MEMBERS)

MEMBER 1 - PET CATALOGUE AND INPUT
Pet.java, PetManager.java, InputHelper.java, FavoriteManager.java,
PetCareGuide.java

MEMBER 2 - MATCHING AND SHELTER INFORMATION
MatchService.java, ShelterInfo.java, AdoptionPolicy.java, ContactValidator.java

MEMBER 3 - ADOPTION AND PROGRAM FLOW
User.java, AdoptionService.java, AdoptionApplication.java,
ApplicationHistory.java, ReportService.java, Main.java

IMPORTANT PROJECT LIMITATIONS
- Pet information is sample data written in PetManager.java.
- Favorites and application history are stored in ArrayLists only while the
  program is running. They are cleared when the application closes.
- Adoption is simulated. No real application is sent to a shelter.
- There is no database, login system or permanent file storage.
- The matching feature gives a sample suggestion and is not a professional
  animal-behaviour assessment.

This is an educational console project. The additional classes are connected
to the menu or adoption workflow; they are not empty placeholder files.
