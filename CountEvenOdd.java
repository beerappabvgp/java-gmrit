public class CountEvenOdd {
    public static void main(String[] args) {
        int n = 10;
        int evenCount = 0;
        int oddCount = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("evenCount: " + evenCount);
        System.out.println("oddCount:  " + oddCount);
    }
}