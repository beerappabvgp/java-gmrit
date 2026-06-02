import java.math.BigInteger;

public class PrintNumbers {
    public static void main(String[] args) {
        // System.out.println("1");
        // System.out.println("2");
        // System.out.println("3");
        // System.out.println("4");
        // System.out.println("5");

        // BigInteger n = new BigInteger("1000000000000000000000");
        // for (BigInteger i = BigInteger.ONE; i.compareTo(n) <= 0; i = i.add(BigInteger.ONE)) {
        //     System.out.println(i);
        // }




        // while loop 

        int n = 5;
        int count = 1;

        while (count <= n) {
            System.out.println("number: " + count);
            count += 1;
        }

    }
}