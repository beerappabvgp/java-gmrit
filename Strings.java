public class Strings {
    public static void main(String[] args) {
        String user1 = "Ganesha";
        String user2 = "Ganesha";
        System.out.println("user1: " + System.identityHashCode(user1));
        System.out.println("user2: " + System.identityHashCode(user2));
        String[] usernames = {
            "anil", "ganesha","vishnu"
        };
        System.out.println("usernames[1]: " + usernames[1]);
        StringBuilder sb = new StringBuilder();
        sb.append("Ganesha");
        System.out.println("sb: " + sb);
        sb.reverse();
        System.out.println("reverse is: " + sb);
    }
}