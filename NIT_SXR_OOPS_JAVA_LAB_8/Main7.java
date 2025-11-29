import java.util.Scanner;
public class Main7 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner sc = new Scanner(System.in);
        ExamPortal portal = new ExamPortal();

        try {
            // Login
            System.out.print("Enter username: ");
            String user = sc.nextLine();

            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            portal.login(user, pass);

            // Answering Questions
            for (int i = 1; i <= portal.getTotalQuestions(); i++) {
                System.out.print("Enter answer for Question " + i + ": ");
                try {
                    int answer = Integer.parseInt(sc.nextLine()); // Handles NumberFormatException
                    portal.answerQuestion(i, answer);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter numeric answers only.");
                    i--; // Retry current question
                }
            }

            // Attempt to submit
            portal.submit();

        } catch (InvalidLoginException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IncompleteSubmissionException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            System.out.println("\nThank you for using the Online Exam Portal!");
            if (portal.isSubmitted()) {
                System.out.println("Your exam has been successfully submitted.");
            } else {
                System.out.println("Your exam was not submitted.");
            }
            sc.close();
        }
    }
}

// Custom Exception for Invalid Login
class InvalidLoginException extends Exception {
    public InvalidLoginException(String message) {
        super(message);
    }
}

// Custom Exception for Incomplete Submission
class IncompleteSubmissionException extends Exception {
    public IncompleteSubmissionException(String message) {
        super(message);
    }
}

// Online Exam Portal Class
class ExamPortal {
    private String username = "student";
    private String password = "pass123";
    private int totalQuestions = 3;
    private int answeredQuestions = 0;
    private boolean submitted = false;

    // Login Method
    public void login(String user, String pass) throws InvalidLoginException {
        if (!user.equals(username) || !pass.equals(password)) {
            throw new InvalidLoginException("Invalid login credentials! Try again.");
        }
        System.out.println("Login successful. Welcome, " + user + "!");
    }

    // Answer Question Method
    public void answerQuestion(int questionNumber, int answer) {
        System.out.println("Answered Question " + questionNumber + " with: " + answer);
        answeredQuestions++;
        
    }

    // Submit Exam Method
    public void submit() throws IncompleteSubmissionException {
        if (answeredQuestions < totalQuestions) {
            throw new IncompleteSubmissionException("Cannot submit exam! All questions must be answered.");
        }
        submitted = true;
        System.out.println("Exam submitted successfully!");
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getAnsweredQuestions() {
        return answeredQuestions;
    }
}

// Main Class
