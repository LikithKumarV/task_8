import java.util.*;

public class Quiz {
    public static void main(String[] args) {

        List<Question> quiz = new ArrayList<>();

        quiz.add(new Question(
                "Who invented Java?",
                new String[]{"Dennis Ritchie", "James Gosling", "Bjarne Stroustrup", "Guido Van Rossum"},
                1));

        quiz.add(new Question(
                "What is the size of int in Java?",
                new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on OS"},
                1));

        quiz.add(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"this", "super", "extends", "implements"},
                2));


        Scanner sc = new Scanner(System.in);
        int score = 0;
        int qNo = 1;

        for (Question q : quiz) {
            System.out.println("\nQ" + qNo++ + ") " + q.getQuestion());

            String[] opts = q.getOptions();
            for (int i = 0; i < opts.length; i++) {
                System.out.println((i + 1) + ". " + opts[i]);
            }

            System.out.print("Your answer (1-4): ");
            int ans = sc.nextInt();

            if (ans - 1 == q.getCorrectIndex()) {
                System.out.println("Correct ");
                score++;
            } else {
                System.out.println("Wrong ");
            }
        }

        System.out.println("\nFinal Score: " + score + "/" + quiz.size());
        sc.close();
    }
}
