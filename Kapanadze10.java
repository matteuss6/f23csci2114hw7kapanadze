public class Kapanadze10 {
    public static void main(String[] args) {
        long sum = 0;

        for (int number = 2; number < 2000000; number++) {
            boolean prime = true;

            for (int divisor = 2; divisor * divisor <= number; divisor++) {
                if (number % divisor == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                sum += number;
            }
        }

        System.out.println(sum);
    }
}
