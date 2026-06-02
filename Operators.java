public class Operators {
    public static void main(String[] args) {
        // arithmetic operators
        int num1 = 10;
        int num2 = 20;
        System.out.println("sum: " + (num1 + num2));
        System.out.println("sub: " + (num2 - num1));
        System.out.println("mul: " + (num1 * num2));
        System.out.println("div: " + (num1 / num2));
        System.out.println("remainder: " + (num1 % num2));

        // comparision operators

        System.out.println("less than: " + (10 < 20));


        // logical operators

        System.out.println("and operator: " + (true && true));
        System.out.println("and operator: " + (true && false));
        System.out.println("and operator: " + (false && true));
        System.out.println("and operator: " + (false && false));



        System.out.println("==================");
         System.out.println("and operator: " + (true & true));
        System.out.println("and operator: " + (true & false));
        System.out.println("and operator: " + (false & true));
        System.out.println("and operator: " + (false & false));
    }
}