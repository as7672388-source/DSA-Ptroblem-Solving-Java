package DSA_Problem_Code.List;

import java.util.*;

public class SEtAllMethods {
    static void main(String[] args) {
        Set<String> set =new HashSet<>();

        //add()	Set me element add karta hai.
        set.add("one");
        set.add("two");
        set.add("three");
        set.add("four");
        set.add("five");
        set.add("six");
        set.add("seven");

        System.out.println("Print set" + set);

        //remove()	Element remove karta hai.
        System.out.println("remove data = "+set.remove("three"));

        //contains()	Element present hai ya nahi check karta hai.
        System.out.println("Check function"+ set.contains("seven"));

        //size()	Total elements return karta hai.
        System.out.println("Check size set"+ set.size());

        //isEmpty()	Set empty hai ya nahi check karta hai.
        System.out.println("Check empty = "+set.isEmpty()); //true / false;

        //addAll()	Dusre collection ke elements add karta hai.
        Set<String> set2 = new HashSet<>();
        set2.add("eight");
        set2.add("nine");
        set2.add("ten");
        set.addAll(set2);
        System.out.println(set);

        //containsAll()	Sab elements present hain ya nahi check karta hai.
        System.out.println(set.containsAll(set2));

        //removeAll()	Dusre collection ke elements remove karta hai.
        set.removeAll(set2);
        System.out.println(set);

        //retainAll()	Sirf common elements rakhta hai.
         Set<String> retain = new HashSet<>();
         retain.add("rams");
         set.retainAll(retain);
        System.out.println(set);

        //Again Add element
        set.add("Eleven");
        set.add("twelve");
        set.add("thirteen");
        System.out.println("print for Iterator");
        //iterator()	Ek-ek element read karta hai.
        Iterator<String> itr = set.iterator();
        while (itr.hasNext()){
            System.out.println(itr.next() +" ");

        }


        //forEach()	Har element par operation perform karta hai.
        System.out.println("privious element ");
        set.forEach(System.out ::println);

        //toArray()	Set ko array me convert karta hai.
         Object arr[] = set.toArray();
        System.out.println(Arrays.toString(arr));

         // clear()	Sare elements remove karta hai.
        set.clear();
        System.out.println(set +"example");

       // Frequency of Element

        List<String> list =
                Arrays.asList("Java","Java","HTML","Java");

        System.out.println(Collections.frequency(list,"Java"));
    }
}
