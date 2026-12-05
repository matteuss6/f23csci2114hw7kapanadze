public class Kapanadze5 {
    public static void main(String[] args) {
        int number = 20;

        while (true) {
            boolean divisible = true;

            for (int divisor = 1; divisor <= 20; divisor++) {
                if (number % divisor != 0) {
                    divisible = false;
                    break;
                }
            }

            if (divisible) {
                System.out.println(number);
                break;
            }

            number += 20;
        }
    }
}

