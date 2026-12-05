public class Kapanadze2 {
    public static void main(String[] args) {
        int first = 1;
        int second = 2;
        int sum = 0;

        while (first <= 4000000) {
            if (first % 2 == 0) {
                sum += first;
            }

            int next = first + second;
            first = second;
            second = next;
        }

        System.out.println(sum);
    }
}