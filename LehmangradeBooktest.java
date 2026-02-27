public class LehmangradeBooktest {
    public static void main(String[] args) {
        LehmanGradeBook gb = new LehmanGradeBook();

        System.out.println("Test- is Passing:"); //checks if test is passing
        System.out.println("70 → " + gb.isPassing(70)); // true
        System.out.println("50 → " + gb.isPassing(50)); // false

        System.out.println("\nTest- get letter grade:");
        System.out.println("95 → " + gb.getLetterGrade(95)); // grade A
        System.out.println("85 → " + gb.getLetterGrade(85)); // grade B
        System.out.println("75 → " + gb.getLetterGrade(75)); // grade C
        System.out.println("65 → " + gb.getLetterGrade(65)); // grade D
        System.out.println("50 → " + gb.getLetterGrade(50)); // grade F

        System.out.println("\nTest- invalid grades:"); //test exceptions (invalid cases)
        try {
            gb.isPassing(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception for isPassing(150): " + e.getMessage());
        }

        try {
            gb.getLetterGrade(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception for getLetterGrade(-5): " + e.getMessage());
        }
    }
}