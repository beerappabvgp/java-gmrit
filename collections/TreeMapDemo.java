import java.util.TreeMap;

public class TreeMapDemo {
    public static void main(String[] args) {
        TreeMap<String, Integer> students = new TreeMap<>();

        // add
        students.put("ganesha", 100);
        students.put("pallavi", 99);
        students.put("anil", 98);

        // read
        System.out.println("Ganesha's marks: " + students.get("ganesha"));
        System.out.println("Pallavi's marks: " + students.get("pallavi"));

        // update
        students.put("anil", 90);
        System.out.println("\n After update anil: " + students);

        // delete
        students.remove("anil");
        System.out.println("After delete anil: " + students);

        // loop
        System.out.println("\n All Students");
        for(String name : students.keySet()) {
            System.out.println(" "  + name + " -> " + students.get(name));
        }

    }
}