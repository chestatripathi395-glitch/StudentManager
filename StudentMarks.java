
    import java.util.Scanner;

    public class StudentMarks {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("How many students? ");
            int n = sc.nextInt();

            int[] marks = new int[n];

            // Take marks input
            for (int i = 0; i < n; i++) {
                System.out.print("Enter marks of student " + (i + 1) + ": ");
                marks[i] = sc.nextInt();
            }

            int sum = 0;
            int max = marks[0];
            int min = marks[0];

            // Find sum, max and min
            for (int i = 0; i < n; i++) {
                sum += marks[i];
                if (marks[i] > max) max = marks[i];
                if (marks[i] < min) min = marks[i];
            }

            double average = (double) sum / n;

            System.out.println("\n--- Result ---");
            System.out.println("Total marks: " + sum);
            System.out.println("Average marks: " + average);
            System.out.println("Highest marks: " + max);
            System.out.println("Lowest marks: " + min);

            sc.close();
        }
    }

