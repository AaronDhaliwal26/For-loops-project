public class Main {
    public static void main(String[] args) {

        System.out.println("question 1");

        // Question 1: Count from 50 to 100
        for (int i = 50; i <= 100; i++) {
            System.out.println(i);
        }

        System.out.println("next - question 2");

        // Question 2: Print odd numbers up to 30
        for (int i = 1; i <= 30; i += 2) {
            System.out.println(i);
        }

        System.out.println("next - question 3");

        // Question 3: Print numbers 1 to 20 and then print the sum
        int sum = 0;
        for (int i = 1; i <= 20; i++) {
            System.out.println(i);
            sum += i;
        }
        System.out.println("sum = " + sum);

        System.out.println("next - question 4");

        // Question 4: Count backwards from 100 to 50
        for (int i = 100; i >= 50; i--) {
            System.out.println(i);
        }

        System.out.println("next - question 5");

        // Question 5: Print numbers divisible by 4 (1 to 50)
        for (int i = 1; i <= 50; i++) {
            if (i % 4 == 0) {
                System.out.println(i);
            }
        }

        System.out.println("next - question 6");

        // Question 6: Count by 5s from 5 to 50
        for (int i = 5; i <= 50; i += 5) {
            System.out.println(i);
        }
    }
}
