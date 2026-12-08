import java.util.Scanner;

public class StudentGradeManagementSystem {

    //ADD STUDENT AND GRADE
    public static int addStudent(Scanner input, String[] names, int[] grades, int count) {
        //Check if the array is full
        if (count >= 50) {
            System.out.println("Maximum number of students reached.");
            return count;
        }

        //Ask for student name until a valid string is entered
        String name;
        do {
            System.out.print("Enter student name: ");
            name = input.nextLine();
        } while (!name.matches("[a-zA-Z ]+")); //keeps asking for a name till a valid String is given

        //Ask for student grade
        int grade;
        
        //Keep asking the user for a grade until a valid grade is entered
        do {
            System.out.print("Enter student grade: ");
            
            //Check if input is an integer
            while(!input.hasNextInt()) {
                System.out.println("Invalid grade! Please enter an integer.");

                //The input field needs the be cleared
                input.nextLine();

                //Prompt for the grade again
                System.out.print("Enter student grade: ");
            }

            grade = input.nextInt();
            input.nextLine();

            //Check if grade is between 0 and 100
            if (grade < 0 || grade > 100) {
                System.out.println("Invalid grade! Please enter an integer between 0 and 100");
            }
        } while(grade < 0 || grade > 100);

        //Store the student grades in array
        //Count starts at 0, so it can be used to identify where in the array the new student is supposed to go
        names[count] = name;
        grades[count] = grade;
        //Increase student count and display successful message
        count++;

        System.out.println("Student has been added successfully!");

        return count;
    }

//DISPLAY STUDENTS AND GRADES
public static void displayStudents(String[] names, int[] grades, int count) {
    //Check if there are students
    if (count == 0) {
        System.out.println("No students have been added.");
        return;
    }
    //Display each student's information
    System.out.println("\n----- STUDENT GRADES -----");

    for (int i = 0; i < count; i++) {
        System.out.println(names[i] + ": " + grades[i]);
    }
}
    //FIND A STUDENTS GRADE
    public static void findStudent(Scanner input, String[] names, int[] grades, int count) {
        //Check if there are students

    if (count == 0) {
        System.out.println("No students have been added.");
        return;
    }
        //Ask for students name

    System.out.print("Enter student name to search: ");
    String searchName = input.nextLine();
     // Search for student in the array
    boolean found = false;
      
    for (int i = 0; i < count; i++) {
        if (names[i].equalsIgnoreCase(searchName)) {
            System.out.println("Student found!");
            System.out.println("Name: " + names[i]);
            System.out.println("Grade: " + grades[i]);
            found = true;
            break;
        }
    }
      // Display a message if student is not found
    if (!found) {
        System.out.println("Student not found.");
    }
}
   //CLASS AVERAGE
public static void calculateAverage(int[] grades, int count) {
    //Check if there are students
    if (count == 0) {
        System.out.println("No students have been added.");
        return;
    }
    //Add all of the grades together
    int total = 0;
    for (int i = 0; i < count; i++) {
        total += grades[i];
    }
    //Calculate and display the class average
    double average = (double) total / count;
    System.out.printf("Class average: %.2f%n", average);
}
    //HIGHEST AND LOWEST GRADES
    public static void findHighestLowest(String[] names, int[] grades, int count) {
        // Check if there are students
    if (count == 0) {
        System.out.println("No students have been added.");
        return;
    }

    // Assume the first student has the highest and lowest grade
    int highest = grades[0];
    int lowest = grades[0];

    int highestIndex = 0;
    int lowestIndex = 0;

    // Compare all students to find the highest and lowest
    for (int i = 1; i < count; i++) {

        if (grades[i] > highest) {
            highest = grades[i];
            highestIndex = i;
        }

        if (grades[i] < lowest) {
            lowest = grades[i];
            lowestIndex = i;
        }
    }

    // Display the highest and lowest grades
    System.out.println("Highest Grade: " + highest);
    System.out.println("Student Name: " + names[highestIndex]);

    System.out.println("Lowest Grade: " + lowest);
    System.out.println("Student Name: " + names[lowestIndex]);
}
    public static void main(String[] args) {
        //Create scanner object
        Scanner input = new Scanner(System.in);

        //Create parallel arrays for student information
        String[] studentNames = new String[50];
        int[] studentGrades = new int[50];

        //Keep count of the number of students
        int studentCount = 0;

        //Store the users menu choice
        int choice;

        //Display welcome message
        System.out.println("Welcome to the Student Grade Management System.");

        do {

            //Display the menu choices
            System.out.println("\n----- MAIN MENU -----");
            System.out.println("1. Add Student and Grade");
            System.out.println("2. Display All Students and Grades");
            System.out.println("3. Find a Student's Grade");
            System.out.println("4. Calculate Class Average");
            System.out.println("5. Find Highest and Lowest Grades");
            System.out.println("6. Exit");

            //Ask user for menu selection
            String menuChoice;
            do {
                System.out.print("Enter your choice: ");
                menuChoice = input.nextLine();
            } while (!menuChoice.matches("[0-9]+"));
            choice = Integer.parseInt(menuChoice);
            System.out.println();

            //Use a switch statement to determine which choice the user made
            switch (choice) {
                case 1: 
                    //ADD STUDENT AND GRADE
                    //assigns the updated student count from add student back into studentCount in the main method
                    studentCount = addStudent(input, studentNames, studentGrades, studentCount);
                    break;

                case 2: 
                    //DISPLAY STUDENTS AND GRADES
                    displayStudents(studentNames, studentGrades, studentCount);
                    break;

                case 3:
                    //FIND A STUDENTS GRADE
                    findStudent(input, studentNames, studentGrades, studentCount);
                    break;

                case 4:
                    //CLASS AVERAGE
                    calculateAverage(studentGrades, studentCount);
                    break;

                case 5:
                    //HIGHEST AND LOWEST GRADES
                    findHighestLowest(studentNames, studentGrades, studentCount);
                    break;
                
                case 6:
                    //EXIT PROGRAM
                    System.out.println("Thank you for using the Student Grade Management System!");
                    break;

                default:
                    //Invalid menu choice
                    System.out.println("Invalid choice! Please select 1-6.");
            }
        }while (choice != 6); //This causes the menu to repeat until the user decides to exit
    }
}
