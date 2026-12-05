public class Kapanadze6 {
    public static void main(String[] args) {
        int sum = 0;
        int sumOfSquares = 0;

        for (int number = 1; number <= 100; number++) {
            sum += number;
            sumOfSquares += number * number;
        }

        int squareOfSum = sum * sum;
        int difference = squareOfSum - sumOfSquares;

        System.out.println(difference);
    }
}