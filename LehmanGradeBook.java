public class LehmanGradeBook {


    public boolean isPassing(int grade) {
        if (grade < 0 || grade > 100) throw new IllegalArgumentException("Error, grade must be between 0 and 100");
        return grade >= 70; //checks for a passing grade
    }


    public char getLetterGrade(int score) {
        if (score < 0 || score > 100) throw new IllegalArgumentException("Error, score must be between 0 and 100");
        if (score >= 90) return 'A';
        if (score >= 80) return 'B';//returns the letter grade
        if (score >= 70) return 'C';
        if (score >= 60) return 'D';
        return 'F';
    }
}