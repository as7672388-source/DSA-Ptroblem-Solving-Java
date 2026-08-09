package DSA_Problem_Code.HasMap;

import java.util.*;

public class Ex2 {
   // Problem 2: Character Frequency Count

    //Problem 3: First Non-Repeated Character
    // Sort List
   static void main(String[] args) {
       // Problem 2: Character Frequency Count

      String str = "abhaySingh";
       Map<Character,Integer> map = new HashMap<>();
       for (char ch : str.toCharArray()){
           map.put(ch,map.getOrDefault(ch,0)+1);

       }
       System.out.println(map);
      // Problem 3: First Non-Repeated Character
       String strs = "aabbccdkda";
       Map<Character,Integer> res = new HashMap<>();

       for (char ch:strs.toCharArray()){
           res.put(ch, res.getOrDefault(ch,0)+1);
       }
     for (Map.Entry<Character,Integer>entry: res.entrySet()){
         if (entry.getValue() == 1){
             System.out.println(entry.getKey());
             break;
         }
     }


       // Problem 3 = Sort List
       List<Integer> list =
               Arrays.asList(5,2,9,1,3);

       Collections.sort(list);

       System.out.println(list);
   }
}
