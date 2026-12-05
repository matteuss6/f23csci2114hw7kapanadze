import java.math.BigInteger;

public class Kapanadze25 {
    public static void main(String[] args) {
        BigInteger first = BigInteger.ONE;
        BigInteger second = BigInteger.ONE;
        int position = 2;

        while (second.toString().length() < 1000) {
            BigInteger next = first.add(second);
            first = second;
            second = next;
            position++;
        }

        System.out.println(position);
    }
}