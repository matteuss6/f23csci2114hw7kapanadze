public class Kapanadze7 {
    public static void main(String[] args) {
        int count = 0;
        int number = 1;

        while (count < 10001) {
            number++;
            boolean prime = true;

            for (int divisor = 2; divisor * divisor <= number; divisor++) {
                if (number % divisor == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                count++;
            }
        }

        System.out.println(number);
    }
}