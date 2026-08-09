package DSA_Problem_Code.HasMap;

import java.util.*;

public class Ex1 {
    // In array list remove duplicate (1,2,3,2,4,4,5);
    static void main(String[] args) {


    List<Integer> list = Arrays.asList(1,2,3,2,4,4,5);
    Set<Integer> unique = new HashSet<>(list);
        System.out.println(unique);

        // USing Hashmap (Without set)
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int num :list){
            map.put(num,1);

        }
        System.out.println(map.keySet());

     //   Remove duplicates with loop;
        List<Integer> unq = new ArrayList<>();

        for (int num : list) {

            boolean isDuplicate = false;

            for (int x : unq) {
                if (x == num) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                unq.add(num);
            }
        }

        System.out.println(unq);
}}
