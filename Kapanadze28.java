public class Kapanadze28 {
    public static void main(String[] args) {
        int number = 1;
        int sum = 1;

        for (int step = 2; step <= 1000; step += 2) {
            for (int corner = 1; corner <= 4; corner++) {
                number += step;
                sum += number;
            }
        }

        System.out.println(sum);
    }
}
