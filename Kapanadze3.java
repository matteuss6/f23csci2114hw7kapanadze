public class Kapanadze3 {
    public static void main(String[] args) {
        long number = 600851475143L;
        long largestFactor = 1;

        for (long factor = 2; factor * factor <= number; factor++) {
            while (number % factor == 0) {
                largestFactor = factor;
                number = number / factor;
            }
        }

        if (number > 1) {
            largestFactor = number;
        }

        System.out.println(largestFactor);
    }
}
