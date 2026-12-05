public class Kapanadze4 {
    public static void main(String[] args) {
        int largest = 0;

        for (int first = 100; first <= 999; first++) {
            for (int second = 100; second <= 999; second++) {
                int product = first * second;
                int number = product;
                int reversed = 0;

                while (number > 0) {
                    int digit = number % 10;
                    reversed = reversed * 10 + digit;
                    number = number / 10;
                }

                if (product == reversed && product > largest) {
                    largest = product;
                }
            }
        }

        System.out.println(largest);
    }
}