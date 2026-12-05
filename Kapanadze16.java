import java.math.BigInteger;

public class Kapanadze16 {
    public static void main(String[] args) {
        BigInteger number = BigInteger.valueOf(2).pow(1000);
        String digits = number.toString();
        int sum = 0;

        for (int position = 0; position < digits.length(); position++) {
            int digit = digits.charAt(position) - '0';
            sum += digit;
        }

        System.out.println(sum);
    }
}
