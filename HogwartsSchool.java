import java.util.*;
// Class to manage sorting and point system of Hogwarts houses
class TheSortingHat {
    // Static variables to store house points, shared across instances
    private static int Gryffindor = 0;
    private static int Slytherin = 0;
    private static int Hufflepuff = 0;
    private static int Ravenclaw = 0;

    private Scanner sc = new Scanner(System.in);
    private static Map<String, String> studentsHouses = new HashMap<>();
    // Method to assign a student to a house randomly
    public String sortStudent(String studentName) {
        String[] houses = {"Gryffindor", "Slytherin", "Hufflepuff", "Ravenclaw"};
        Random rand = new Random();
        int houseIndex = rand.nextInt(houses.length);
        String house = houses[houseIndex];
        studentsHouses.put(studentName, house);
        System.out.println(studentName + " has been sorted into " + house + " house.");
        return house;
    }
    // Method to display assigned students and their houses
    public void displayStudentsAndHouses() {
        System.out.println("     STUDENT HOUSE ASSIGNMENTS    ");
        for (Map.Entry<String, String> entry : studentsHouses.entrySet()) {
            System.out.println(entry.getKey() + " has been assigned to " + entry.getValue() + " House.");
        }
    }
    //method to add point
    public void addPoint(int point) {
        displayHouse();
        int i = sc.nextInt();
        sc.nextLine();
        
        switch (i) {
            case 1 -> Gryffindor += point;
            case 2 -> Slytherin += point;
            case 3 -> Hufflepuff += point;
            case 4 -> Ravenclaw += point;
            default -> {
                System.out.println("Enter a valid house");
                losePoint(point);
            }
        }
    }
    //method to reduce point
    public void losePoint(int point) {
        displayHouse();
        int i = sc.nextInt();
        sc.nextLine();
        
        switch (i) {
            case 1 -> Gryffindor -= point;
            case 2 -> Slytherin -= point;
            case 3 -> Hufflepuff -= point;
            case 4 -> Ravenclaw -= point;
            default -> {
                System.out.println("Enter a valid house");
                losePoint(point);
            }
        }
    }
    // Method to display available house options
    public void displayHouse() {
        System.out.println("Press 1 for Gryffindor");
        System.out.println("Press 2 for Slytherin");
        System.out.println("Press 3 for Hufflepuff");
        System.out.println("Press 4 for Ravenclaw");
        System.out.println("Press 0 for exit");
    }
    
    //method to display point table
    public void displayPoint() {
        System.out.println("     POINT TABLE    ");
        System.out.println("Gryffindor: " + Gryffindor);
        System.out.println("Slytherin: " + Slytherin);
        System.out.println("Hufflepuff: " + Hufflepuff);
        System.out.println("Ravenclaw: " + Ravenclaw);
    }
} 
// Main class to run the Hogwarts sorting and point system
public class HogwartsSchool {
    public static void main(String[] args) {
        TheSortingHat hogwart = new TheSortingHat();
            }
}
