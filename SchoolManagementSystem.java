/*
School Management System
ITC Lab Project
First Semester – Software Engineering

Features:
- Add Student
- Delete Student
- Sort by Roll, Midterm, Final, Grade
- Filter by Marks
- Filter by Grade

Developed by: Hooria Mahmood
*/
import java.util.Scanner;

public class SchoolManagementSystem {
    // arrays to use enter data
    private static int[] rollNumbers = new int[100];
    private static float[] midtermMarks = new float[100];
    private static float[] finalMarks = new float[100];
    private static int[] classes = new int[100];
    private static char[] grades = new char[100];
    //Variabe to track current number of student
    private static int studentCount = 0;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        initializeData();

        int choice;
        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter a number between 1-18 or 0 to exit.");
                scanner.next();
            }
            choice = scanner.nextInt();
              // Applying Bubble Sort algorithm
            switch (choice) {
                case 1: sortAndDisplay(true, 1); break;
                case 2: sortAndDisplay(false, 1); break;
                case 3: sortAndDisplay(true, 2); break;
                case 4: sortAndDisplay(false, 2); break;
                case 5: sortAndDisplay(true, 3); break;
                case 6: sortAndDisplay(false, 3); break;
                case 7: sortAndDisplay(true, 4); break;
                case 8: sortAndDisplay(false, 4); break;
                case 9: addStudent(scanner); break;
                case 10: deleteStudent(scanner); break;
                case 11: displayByFinalMarks(scanner, true, false); break;
                case 12: displayByFinalMarks(scanner, true, true); break;
                case 13: displayByFinalMarks(scanner, false, false); break;
                case 14: displayByFinalMarks(scanner, false, true); break;
                case 15: displayByGrade(scanner, true, false); break;
                case 16: displayByGrade(scanner, true, true); break;
                case 17: displayByGrade(scanner, false, false); break;
                case 18: displayByGrade(scanner, false, true); break;
                case 0: System.out.println("Exiting program..."); break;
                default: System.out.println("Invalid choice! Try again."); break;
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void initializeData() {
        for (int i = 0; i < 50; i++) {
            rollNumbers[i] = 100 + i;                  // Unique roll numbers
            midtermMarks[i] = (float) (Math.random() * 51);   // 0-50
            finalMarks[i] = 50 + (float) (Math.random() * 51); // 50-100
            classes[i] = (i % 3) + 1;                 // Class 1-3
            grades[i] = calculateGrade(finalMarks[i]);
        }
    }

    private static char calculateGrade(float marks) {
        if (marks < 50) return 'F';
        else if (marks <= 59) return 'D';
        else if (marks <= 72) return 'C';
        else if (marks <= 85) return 'B';
        else return 'A';
    }


    private static void displayMenu() {
        System.out.println("\n========== SCHOOL MANAGEMENT SYSTEM ==========");
        System.out.println("1. Sort and display (Roll No. Ascending)");
        System.out.println("2. Sort and display (Roll No. Descending)");
        System.out.println("3. Sort and display (Midterm Ascending)");
        System.out.println("4. Sort and display (Midterm Descending)");
        System.out.println("5. Sort and display (Final Ascending)");
        System.out.println("6. Sort and display (Final Descending)");
        System.out.println("7. Sort and display (Grade Ascending)");
        System.out.println("8. Sort and display (Grade Descending)");
        System.out.println("9. Add new student");
        System.out.println("10. Delete student by roll number");
        System.out.println("11. Display > X in Final (Descending)");
        System.out.println("12. Display > X in Final (Ascending)");
        System.out.println("13. Display <= X in Final (Descending)");
        System.out.println("14. Display <= X in Final (Ascending)");
        System.out.println("15. Display > X Grade (Descending)");
        System.out.println("16. Display > X Grade (Ascending)");
        System.out.println("17. Display <= X Grade (Descending)");
        System.out.println("18. Display <= X Grade (Ascending)");
        System.out.println("0. Exit");
        System.out.println("==============================================");
    }


    private static void sortAndDisplay(boolean ascending, int sortType) {
        int[] indices = new int[studentCount];
        for (int i = 0; i < studentCount; i++) indices[i] = i;

        for (int i = 0; i < studentCount - 1; i++) {
            for (int j = 0; j < studentCount - i - 1; j++) {
                int idx1 = indices[j], idx2 = indices[j + 1];
                boolean swap = false;

                switch (sortType) {
                    case 1: swap = ascending ? rollNumbers[idx1] > rollNumbers[idx2]
                            : rollNumbers[idx1] < rollNumbers[idx2]; break;
                    case 2: swap = ascending ? midtermMarks[idx1] > midtermMarks[idx2]
                            : midtermMarks[idx1] < midtermMarks[idx2]; break;
                    case 3: swap = ascending ? finalMarks[idx1] > finalMarks[idx2]
                            : finalMarks[idx1] < finalMarks[idx2]; break;
                    case 4: swap = ascending ? gradeToValue(grades[idx1]) > gradeToValue(grades[idx2])
                            : gradeToValue(grades[idx1]) < gradeToValue(grades[idx2]); break;
                }

                if (swap) {
                    int temp = indices[j];
                    indices[j] = indices[j + 1];
                    indices[j + 1] = temp;
                }
            }
        }

        System.out.println("\n========== STUDENT RECORDS ==========");
        System.out.printf("%-8s %-10s %-10s %-6s %-5s\n","RollNo","Midterm","Final","Class","Grade");
        for (int i = 0; i < studentCount; i++) {
            int idx = indices[i];
            System.out.printf("%-8d %-10.1f %-10.1f %-6d %-5c\n",
                    rollNumbers[idx], midtermMarks[idx], finalMarks[idx], classes[idx], grades[idx]);
        }
    }

    private static int gradeToValue(char grade) {
        switch (Character.toUpperCase(grade)) {
            case 'A': return 5;
            case 'B': return 4;
            case 'C': return 3;
            case 'D': return 2;
            case 'F': return 1;
            default: return 0;
        }
    }

    private static void addStudent(Scanner sc) {
        if (studentCount >= 100) { System.out.println("Database full!"); return; }

        System.out.println("\n========== ADD NEW STUDENT ==========");
        int roll;
        boolean unique;
        do {
            System.out.print("Enter Roll Number: ");
            roll = sc.nextInt();
            unique = true;
            for (int i = 0; i < studentCount; i++)
                if (rollNumbers[i] == roll) { System.out.println("Duplicate Roll Number!"); unique = false; break; }
        } while (!unique);

        float midterm;
        do {
            System.out.print("Enter Midterm Marks (0-50): ");
            midterm = sc.nextFloat();
        } while (midterm < 0 || midterm > 50);

        float finalMark;
        do {
            System.out.print("Enter Final Marks  (0-100): ");
            finalMark = sc.nextFloat();
        } while (finalMark < 0 || finalMark > 100);

        int cls;
        do {
            System.out.print("Enter Class (1-10): ");
            cls = sc.nextInt();
        } while (cls < 1 || cls > 10);

        rollNumbers[studentCount] = roll;
        midtermMarks[studentCount] = midterm;
        finalMarks[studentCount] = finalMark;
        classes[studentCount] = cls;
        grades[studentCount] = calculateGrade(finalMark);
        studentCount++;
        System.out.println("Student added successfully!");
    }

    private static void deleteStudent(Scanner sc) {
        System.out.print("Enter Roll Number to delete: ");
        int roll = sc.nextInt();
        int index = -1;
        for (int i = 0; i < studentCount; i++)
            if (rollNumbers[i] == roll) { index = i; break; }

        if (index == -1) { System.out.println("Student not found!"); return; }

        for (int i = index; i < studentCount - 1; i++) {
            rollNumbers[i] = rollNumbers[i + 1];
            midtermMarks[i] = midtermMarks[i + 1];
            finalMarks[i] = finalMarks[i + 1];
            classes[i] = classes[i + 1];
            grades[i] = grades[i + 1];
        }
        studentCount--;
        System.out.println("Student deleted successfully!");
    }

    private static void displayByFinalMarks(Scanner sc, boolean greaterThan, boolean ascending) {
        System.out.print("Enter threshold mark X: ");
        float X = sc.nextFloat();

        int countMatch = 0;
        for (int i = 0; i < studentCount; i++)
            if ((greaterThan && finalMarks[i] > X) || (!greaterThan && finalMarks[i] <= X))
                countMatch++;

        if (countMatch == 0) { System.out.println("No matching students found!"); return; }

        int[] indices = new int[countMatch];
        int idx = 0;
        for (int i = 0; i < studentCount; i++)
            if ((greaterThan && finalMarks[i] > X) || (!greaterThan && finalMarks[i] <= X))
                indices[idx++] = i;

        for (int i = 0; i < countMatch - 1; i++) {
            for (int j = 0; j < countMatch - i - 1; j++) {
                boolean swap = ascending ? finalMarks[indices[j]] > finalMarks[indices[j + 1]]
                        : finalMarks[indices[j]] < finalMarks[indices[j + 1]];
                if (swap) { int temp = indices[j]; indices[j] = indices[j + 1]; indices[j + 1] = temp; }
            }
        }

        System.out.println("\nRollNo  Midterm  Final   Class  Grade");
        for (int i = 0; i < countMatch; i++) {
            int id = indices[i];
            System.out.printf("%-7d %-8.1f %-7.1f %-6d %-5c\n",
                    rollNumbers[id], midtermMarks[id], finalMarks[id], classes[id], grades[id]);
        }
    }

    private static void displayByGrade(Scanner sc, boolean greaterThan, boolean ascending) {
        System.out.print("Enter threshold grade X (A/B/C/D/F): ");
        char X = Character.toUpperCase(sc.next().charAt(0));
        int gradeVal = gradeToValue(X);

        int countMatch = 0;
        for (int i = 0; i < studentCount; i++) {
            int gv = gradeToValue(grades[i]);
            if ((greaterThan && gv > gradeVal) || (!greaterThan && gv <= gradeVal)) countMatch++;
        }

        if (countMatch == 0) { System.out.println("No matching students found!"); return; }

        int[] indices = new int[countMatch];
        int idx = 0;
        for (int i = 0; i < studentCount; i++) {
            int gv = gradeToValue(grades[i]);
            if ((greaterThan && gv > gradeVal) || (!greaterThan && gv <= gradeVal)) indices[idx++] = i;
        }

        for (int i = 0; i < countMatch - 1; i++) {
            for (int j = 0; j < countMatch - i - 1; j++) {
                int g1 = gradeToValue(grades[indices[j]]);
                int g2 = gradeToValue(grades[indices[j + 1]]);
                boolean swap = ascending ? g1 > g2 : g1 < g2;
                if (swap) { int temp = indices[j]; indices[j] = indices[j + 1]; indices[j + 1] = temp; }
            }
        }

        System.out.println("\nRollNo  Midterm  Final   Class  Grade");
        for (int i = 0; i < countMatch; i++) {
            int id = indices[i];
            System.out.printf("%-7d %-8.1f %-7.1f %-6d %-5c\n",
                    rollNumbers[id], midtermMarks[id], finalMarks[id], classes[id], grades[id]);
        }
    }
}
