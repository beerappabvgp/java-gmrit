import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {
        // create a new ArrayList 
        ArrayList<String> students = new ArrayList<>();

        // add
        students.add("Ganesha");
        students.add("Shiva");
        students.add("Vishnu");

        // read 

        System.out.println("Student at index 0 is: " + students.get(0));
        // length of the array
        System.out.println("Total Students: " + students.size());
        System.out.println("Contains Vishnu ? " + students.contains("Vishnu"));

        // update
        students.set(1, "Anil");
        System.out.println("\n After update: " + students);

        // delete
        students.remove(1);
        System.out.println("After delete : " + students);

        // loop
        System.out.println("\n Al students: ");
        for(String s : students) {
            System.out.println(" " + s);
        }
    }
}