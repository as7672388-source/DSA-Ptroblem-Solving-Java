package DSA_Problem_Code.List;

import java.util.*;

public class Collection_All_Code {

    static void main(String[] args) {


        //🔥 Most Asked Collection Coding Questions
        //Reverse an ArrayList.

        List<String> list = new ArrayList<>();
        list.add("Code");
        list.add("sakshi");
        list.add("akshay");
        list.add("niraj");
        list.add("ninja");
        list.add("Jahrmule");

        System.out.println("Print list" +list);

        Collections.reverse(list);
        System.out.println("reverse code : ="+list);

        //Sort a List in ascending and descending order.
List<Integer> listInt  = Arrays.asList(12,4,56,23,78,4,3,56,8,87,87,3,56);

        Collections.sort(listInt);
        System.out.println("Assending = " +listInt);
        Collections.sort(listInt.reversed());
        System.out.println(listInt);

        //Remove duplicates from a List.
        Set<Integer> Set = new HashSet<>(listInt);
        System.out.println("Original Data: =" +Set);
        System.out.println("Unique data : ="+Set);

        //Find duplicate elements in a List.
        Set = new HashSet<>(listInt);
       for (Integer num: listInt)
        if (!Set.add(num)){
            System.out.println("Duplicate Elements =" +num);
        }
        //Count the frequency of characters/elements using HashMap.

        List<String> str = Arrays.asList("Abhay","aman","ram","siya","ram","Abhay");
      // Collections.frequency(Collections<String>,"Abahy");

        // Method 1: Find Frequency of Integers (Interview Most Asked)
        List<Integer> list1 = Arrays.asList(12,32,34,2,3,45,2,3);

        HashMap<Integer,Integer> hash = new HashMap<>();
        for (Integer num : list1){
            hash.put(num,hash.getOrDefault(num,0)+1);
            System.out.println(hash);

            for (Map.Entry<Integer, Integer> entry : hash.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
        //Method 2: Print Each Frequency
        for (Map.Entry<Integer, Integer> entry : hash.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        //Reverse a String using Stack.

        String st = "abhay";

        Stack<String> sta = new Stack<>();


        //Find common elements between two Lists.
        //Merge two Lists.
        //Iterate a HashMap.

        //Sort a HashMap by key.
        //Sort custom objects using Comparable.
        //Sort custom objects using Comparator.
        //Find the maximum and minimum element.
        //Convert a List to a Set and vice versa.
        //Remove elements safely using an Iterator.
        //Implement a Queue using LinkedList.
        //Use a PriorityQueue to process elements by priority.
        //Find the first non-repeated character using LinkedHashMap.
        //Count occurrences of words using HashMap.
        //Explain and demonstrate ConcurrentHashMap with a simple multithreaded example.
        //
        //Ye 20 coding questions Java Collections interviews me sabse zyada puche jaate hain aur freshers se lekar experienced candidates tak ke liye important hain.
        //
        //all collectiont code quetion
        //
        //Agar aap Java Collection Framework ki interview preparation kar rahe hain, to ye 30 most important coding questions hain jo fresher aur Spring Boot interviews me bahut puche jaate hain.
        //
        //List (ArrayList / LinkedList)
        //1. Create an ArrayList and add elements.
        //2. Traverse ArrayList using for loop.
        //3. Traverse ArrayList using Iterator.
        //4. Traverse ArrayList using enhanced for-each.
        //5. Reverse an ArrayList.
        //6. Sort ArrayList in ascending order.
        //7. Sort ArrayList in descending order.
        //8. Find maximum and minimum element.
        //9. Remove duplicate elements from a List.
        //10. Find duplicate elements in a List.
        //11. Merge two Lists.
        //12. Find common elements between two Lists.
        //13. Convert List to Array.
        //14. Convert Array to List.
        //15. Convert List to Set.
        //Set (HashSet / LinkedHashSet / TreeSet)
        //16. Create a HashSet and remove duplicates.
        //17. Traverse HashSet using Iterator.
        //18. Find union of two Sets.
        //19. Find intersection of two Sets.
        //20. Find difference between two Sets.
        //21. Sort elements using TreeSet.
        //22. Convert Set to List.
        //Map (HashMap / TreeMap / LinkedHashMap)
        //23. Create a HashMap and insert key-value pairs.
        //24. Iterate HashMap using entrySet().
        //25. Iterate HashMap using keySet().
        //26. Iterate HashMap using forEach().
        //27. Count frequency of characters using HashMap.
        //28. Count frequency of words in a sentence.
        //29. Find duplicate elements using HashMap.
        //30. Sort HashMap by key using TreeMap.
        //Queue
        //31. Create Queue using LinkedList.
        //32. Perform Queue operations (add, offer, poll, peek).
        //33. Implement a Printer Queue.
        //34. Use PriorityQueue to sort elements.
        //Stack
        //35. Push and Pop operations.
        //36. Reverse a String using Stack.
        //37. Check balanced parentheses using Stack.
        //38. Convert Infix to Postfix (Intermediate).
        //Iterator
        //39. Remove elements safely using Iterator.
        //40. Traverse List using ListIterator (forward and backward).
        //Comparable & Comparator
        //41. Sort Student objects by ID using Comparable.
        //42. Sort Student objects by Name using Comparator.
        //43. Sort Employee objects by Salary.
        //44. Sort Employee objects by Age.
        //Collections Utility Class
        //45. Use Collections.sort().
        //46. Use Collections.reverse().
        //47. Use Collections.shuffle().
        //48. Use Collections.frequency().
        //49. Use Collections.max() and Collections.min().
        //50. Use Collections.swap().
        //HashMap Internal Practice
        //51. Find first non-repeated character.
        //52. Find first repeated character.
        //53. Find character with maximum frequency.
        //54. Count vowels using HashMap.
        //55. Group words by their length.
        //Advanced Collection Questions
        //56. Difference between HashMap and ConcurrentHashMap with code.
        //57. Demonstrate Fail-Fast Iterator.
        //58. Demonstrate Fail-Safe Iterator.
        //59. Create a synchronized List using Collections.synchronizedList().
        //60. Use ConcurrentHashMap with multiple threads.
    }
}
