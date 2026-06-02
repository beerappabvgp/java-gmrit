import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        // create 
        LinkedList<String> students = new LinkedList<>();

        // add
        students.add("Ganesha");
        students.add("Shiva");
        students.add("vishnu");

        // read

        System.out.println("get(0) : " + students.get(0));
        System.out.println("size() : " + students.size());
        System.out.println("contains vishnu: " + students.contains("vishnu"));

        // loop
        for (String s : students) {
            System.out.println(" " + s);
        }

        // update
        students.set(1, "Anil");
        System.out.println("After set(1) : " + students);

        // remove

        students.remove(1);
        System.out.println("students after delete: " + students);
    }
}