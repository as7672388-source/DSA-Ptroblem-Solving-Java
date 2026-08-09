package DSA_Problem_Code.List;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class QueueAllMethods {
    static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        //add()	Queue ke end me element add karta hai. Agar add nahi ho paya to exception deta hai.
        // 1. add()
        queue.add("Java");
        queue.add("Spring");
        queue.add("MySQL");
        queue.add("HTML");

        System.out.println("1. add(): " + queue);

        //offer()	Queue ke end me element add karta hai. Agar add nahi ho paya to false return karta hai.
        // 2. offer()
        queue.offer("CSS");
        System.out.println("2. offer(): " + queue);

        //remove()	Front ka element remove karta hai. Empty queue par exception deta hai.
        // 5. remove()
        System.out.println("5. remove(): " + queue.remove());
        System.out.println(queue);

        //poll()	Front ka element remove karta hai. Empty queue par null return karta hai.
        // 6. poll()
        System.out.println("6. poll(): " + queue.poll());
        System.out.println(queue);

        //element()	Front element ko bina remove kiye return karta hai. Empty queue par exception deta hai.
        // 3. element()
        System.out.println("3. element(): " + queue.element());

        //peek()	Front element ko bina remove kiye return karta hai. Empty queue par null return karta hai.
        // 4. peek()
        System.out.println("4. peek(): " + queue.peek());

        //contains()	Check karta hai element queue me present hai ya nahi.
        // 7. contains()
        System.out.println("7. contains(MySQL): "
                + queue.contains("MySQL"));

        //size()	Queue me total elements batata hai.
        // 8. size()
        System.out.println("8. size(): " + queue.size());

        //isEmpty()	Queue empty hai ya nahi check karta hai.
        // 9. isEmpty()
        System.out.println("9. isEmpty(): "
                + queue.isEmpty());

        //iterator()	Queue ke elements ko ek-ek karke read karta hai.
        // 10. iterator()
        System.out.print("10. iterator(): ");

        Iterator<String> itr = queue.iterator();

        while (itr.hasNext()) {
            System.out.print(itr.next() + " ");
        }
        System.out.println();
        //forEach()	Har element par operation perform karta hai.
        // 11. forEach()
        System.out.println("11. forEach():");

        queue.forEach(System.out::println);

        //toArray()	Queue ko array me convert karta hai.
        // 12. toArray()
        Object[] arr = queue.toArray();

        System.out.println("12. toArray(): "
                + Arrays.toString(arr));
        //clear()	Queue ke sare elements remove kar deta hai.
        // 13. clear()
        queue.clear();

        System.out.println("13. clear(): " + queue);


    }
}
