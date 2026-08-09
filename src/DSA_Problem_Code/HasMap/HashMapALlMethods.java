package DSA_Problem_Code.HasMap;

import java.util.HashMap;
import java.util.Map;

public class HashMapALlMethods {
    static void main(String[] args) {


        //1 Create HashMap

        HashMap<Integer,String> students = new HashMap<>();

        //2. put() add key value pair
        students.put(121,"Abhay");
        students.put(122,"Rams");
        students.put(123,"Raja");
        students.put(124,"Rohit");
        System.out.println("Original Map" +students);

        //3. get() ->retrieve value using key

        System.out.println("Student 122" +students.get(122));

        System.out.println("Student 123"+students.get(123));

      // 4. -> getOrDefault()-> value nhi mili to default return;

        System.out.println(
                "Student 324" +students.getOrDefault(324,"Not found")
        );

        // 5. containsKey() -> key exist karti hai kya nhi

        System.out.println(
                "Key 102 exists: " + students.containsKey(111)
        );

        //6. containsValve() - value exists karti hai ya nhi

        System.out.println(
                "Value Rams exists"+ students.containsValue("Rams")
        );

        //7. size()- total entries

        System.out.println("Total Entries" + students.size());

        // 8. isEmpty() - map entity hai ya nhi

        System.out.println(
                "Student is Empty"+students.isEmpty()
        );

        //9. - keySet() - all keys
        System.out.println(
                "All keyes"+ students.keySet()
        );

        // 10. values () - all values
        System.out.println(
                "All values"+students.values()
        );

        //11. entrySet() - all key-values pair

        System.out.println(
                "All entries:"+ students.entrySet()
        );

        //12. putIfAbsent() - key absent ho tabhi add karega

        students.putIfAbsent(103,"Suresh");
        students.putIfAbsent(104,"Nira");  // replace nhi hoga
        System.out.println("After putIfAbsent" + students);

        //13. replace() -> existing key value change;
        students.replace(103,"suresh kumar");
        System.out.println("After replace" + students);

        // 14. replace(key,oldValue,newValue)

        boolean replaced = students.replace(103,"suresh kumar", "Arjun");
        System.out.println("Replace successful = "+ replaced);

        //remove(key) - key - value pair delete
        students.remove(104);
        System.out.println("After remove key 104" +students);

        //  16. remove(key,value) -- tabhi remove jab dno match kare
        boolean removed = students.remove(122,"Rams");
        System.out.println("Remove 122 Rams"+ removed);

        // 17. forEach() - loop through map
        System.out.println("\n using forEach:");
        students.forEach((id,name) ->
                System.out.println(id+"->"+name));

        //18. entrySet() loop - interview preferred
        System.out.println("\n Using EntrySet:");

        for (Map.Entry<Integer,String> entry:students.entrySet()){
            System.out.println(
                    "ID:" + entry.getKey()+
                            ", Name" + entry.getValue()
            );



            //Next day

            // 19. computeIfAbsent() - key missing ho to value create
            students.computeIfAbsent(106, id -> "Student-" + id);
            System.out.println("After computeIfAbsent: " + students);

            // 20. computeIfPresent() - key present ho to update
            students.computeIfPresent(101, (id, name) -> name.toUpperCase());
            System.out.println("After computeIfPresent: " + students);

            // 21. compute() - present/missing dono cases me calculate
            students.compute(107, (id, name) -> {
                if (name == null) {
                    return "New Student";
                }
                return name + " Updated";
            });

            // 22. merge() - existing value ke saath merge/update
            students.merge(101, " Singh", (oldValue, newValue) ->
                    oldValue + newValue
            );

            System.out.println("After compute and merge: " + students);

            // 23. clear() - all entries delete
            students.clear();

            // 24. isEmpty() after clear
            System.out.println("After clear, map empty: " + students.isEmpty());


        }
    }
}
