import java.util.HashMap;
import java.util.Map;


public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();

        // add
        students.put("anil", 99);
        students.put("ravi", 87);
        students.put("pallavi", 100);

        // read

        System.out.println("Pallavi's marks: " + students.get("pallavi"));
        System.out.println("Anil's marks " + students.get("anil"));

        System.out.println(students.containsKey("anil"));
        System.out.println("pallavi's marks: " + students.containsValue(100));

        // update
        students.put("anil", 98);
        System.out.println("After update: " + students.get("anil"));

        // delete methods
        students.remove("ravi");
        //   loop through both keys and values 
        System.out.println("key + value ---");
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(" " + entry.getKey() + "->" + entry.getValue());
        }
    }
}