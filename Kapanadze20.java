import java.math.BigInteger;

public class Kapanadze20 {
    public static void main(String[] args) {
        BigInteger factorial = BigInteger.ONE;

        for (int number = 1; number <= 100; number++) {
            factorial = factorial.multiply(BigInteger.valueOf(number));
        }

        String digits = factorial.toString();
        int sum = 0;

        for (int position = 0; position < digits.length(); position++) {
            int digit = digits.charAt(position) - '0';
            sum += digit;
        }

        System.out.println(sum);
    }
}
