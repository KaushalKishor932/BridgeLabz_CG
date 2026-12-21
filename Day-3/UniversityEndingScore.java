import java.util.Scanner;

public class UniversityEndingScore {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three subject marks: ");

        int firstSubjectMarks = sc.nextInt();
        int secondSubjectMarks = sc.nextInt();
        int thirdSubjectMarks = sc.nextInt();

        double totalMarks = firstSubjectMarks + secondSubjectMarks + thirdSubjectMarks;

        double percentage = (totalMarks / 300) * 100;
        double score = percentage / 10;

        String standing;

        if (firstSubjectMarks < 40 || secondSubjectMarks < 40 || thirdSubjectMarks < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 && firstSubjectMarks >= 50 &&
                 secondSubjectMarks >= 50 && thirdSubjectMarks >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, standing);

        sc.close();
    }
}