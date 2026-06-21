import java.util.Scanner;

public class QuizGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;
        int answer;

        System.out.println("===== JAVA QUIZ GAME =====");

        // Question 1
        System.out.println("\n1. Who developed Java?");
        System.out.println("1. Microsoft");
        System.out.println("2. Sun Microsystems");
        System.out.println("3. Google");
        System.out.println("4. Apple");

        answer = sc.nextInt();

        if (answer == 2) {
            score++;
             System.out.println("Correct Answer!");
        }
        else {
            System.out.println("Wrong Answer! The correct answer is Sun Microsystems.");
        }

        // Question 2
        System.out.println("\n2. Which keyword is used to create an object?");
        System.out.println("1. create");
        System.out.println("2. object");
        System.out.println("3. new");
        System.out.println("4. make");

        answer = sc.nextInt();

        if (answer == 3) {
            score++;
             System.out.println("Correct Answer!");
        }
        else {
            System.out.println("Wrong Answer! The correct answer is new.");
        }

        // Question 3
        System.out.println("\n3. Which of these is not a Java data type?");
        System.out.println("1. int");
        System.out.println("2. float");
        System.out.println("3. string");
        System.out.println("4. char");

        answer = sc.nextInt();

        if (answer == 3) {
            score++;
             System.out.println("Correct Answer!");
        }
        else {
            System.out.println("Wrong Answer! The correct answer is string.");
        }

        // Question 4
        System.out.println("\n4. Java is a?");
        System.out.println("1. Programming Language");
        System.out.println("2. Browser");
        System.out.println("3. Database");
        System.out.println("4. Operating System");

        answer = sc.nextInt();

        if (answer == 1) {
            score++;
             System.out.println("Correct Answer!");
        }
        else {
            System.out.println("Wrong Answer! The correct answer is Programming Language.");
        }

        // Question 5
        System.out.println("\n5. Which loop is used when iterations are known?");
        System.out.println("1. while");
        System.out.println("2. do-while");
        System.out.println("3. for");
        System.out.println("4. switch");

        answer = sc.nextInt();

        if (answer == 3) {
            score++;
            System.out.println("Correct Answer!");
        }
         
        else {
            System.out.println("Wrong Answer! The correct answer is for.");
        }


         System.out.println("\n5. Best Language for Leadn in 3rd year?");
        System.out.println("1. Java");
        System.out.println("2. Python");
        System.out.println("3. C++");
        System.out.println("4. JavaScript");

        answer = sc.nextInt();

        if (answer == 1||answer == 2 ||answer == 3||answer == 4) {
            score++;
            System.out.println("Correct Answer!");
        }
         
        else {
            System.out.println("Wrong Answer! The correct answer is for.");
        }

        System.out.println("\n===== RESULT =====");

        System.out.println("Your Score: " + score + "/5");

        if (score == 5) {
            System.out.println("Excellent!");
        } else if (score >= 3) {
            System.out.println("Good Job!");
        } else {
            System.out.println("Keep Practicing!");
        }
        sc.close();
    }
}


