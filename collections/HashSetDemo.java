import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<String> students = new HashSet<>();

        // add
        students.add("ganesha");
        students.add("anil");
        students.add("pallavi");

        System.out.println("size of set before adding duplicate is : " + students.size());

        students.add("pallavi");
        System.out.println("size of set after adding duplicate is : " + students.size());

        // read the data 
        System.out.println("contains pallavi or not  ... " + students.contains("pallavi"));

        // loop
        System.out.println("-- for each --");
        for (String s: students) {
            if (s != null) {
                System.out.println(" " + s);
            }
        }
    }
}