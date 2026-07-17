import java.util.HashMap;

public class HashMap {

    public static void main(String[] args) {

        // Create HashMap
        HashMap<String, Integer> students = new HashMap<>();

        // put()
        students.put("Spoorthi", 95);
        students.put("Rohitha", 88);
        students.put("Sahithi", 90);
        students.put("Priyanka", 85);

        // Display HashMap
        System.out.println("HashMap: " + students);

        // get()
        System.out.println("\nMarks of Rohitha: " + students.get("Rohitha"));

        // containsKey()
        System.out.println("Contains Spoorthi? " + students.containsKey("Spoorthi"));

        // containsValue()
        System.out.println("Contains Marks 90? " + students.containsValue(90));

        // size()
        System.out.println("Number of Students: " + students.size());

        // putIfAbsent()
        students.putIfAbsent("Anjali", 89);
        System.out.println("\nAfter putIfAbsent:");
        System.out.println(students);

        // remove()
        students.remove("Priyanka");
        System.out.println("\nAfter Removing Priyanka:");
        System.out.println(students);

        // keySet()
        System.out.println("\nStudent Names:");
        System.out.println(students.keySet());

        // values()
        System.out.println("\nStudent Marks:");
        System.out.println(students.values());

        // entrySet()
        System.out.println("\nStudent Details:");
        for (HashMap.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // isEmpty()
        System.out.println("\nIs HashMap Empty? " + students.isEmpty());

        // clear()
        students.clear();
        System.out.println("\nAfter clear(): " + students);

        // isEmpty() after clear
        System.out.println("Is HashMap Empty? " + students.isEmpty());
    }
}

        // Display frequencies
        System.out.println("\nWord Frequencies:");

        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }

        sc.close();
    }
}