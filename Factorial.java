import java.math.BigInteger;

public class Factorial {
    public static void main(String[] args) {
        long n = 1000000000;
        BigInteger fact = BigInteger.ONE;
        for (int i = 1; i <= n; i++) {
            fact = fact.multiply(BigInteger.valueOf(i));
        }
        System.out.println("Factorial is: " + fact);
    }
}

// 304140932017