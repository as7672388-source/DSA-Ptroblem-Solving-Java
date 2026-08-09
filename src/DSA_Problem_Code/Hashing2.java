package DSA_Problem_Code;

import java.beans.Introspector;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Hashing2 {

    // HashMAP = store pairs  of value;  =  i.e key and value = country name & Country Population
    static void main(String[] args) {
        // Country(Key), population(value)
        HashMap<String,Integer> map = new HashMap<>();


        //Insertion
        map.put("India",130);
        map.put("China",150);
        map.put("U.S", 30);

        System.out.println(map);

        map.put("China",189);
        System.out.println(map);

        //Search
    if (map.containsKey("Indonesia")) {              // contains all data
        System.out.println("key present in the map");
    }
    else {
        System.out.println("key i not present");
    }

    int arr[] = {12,14,15};
    for (int i = 0;i<3;i++){
        System.out.print(arr[i]+ " ");
    }
        System.out.println();


    for (int val : arr){
        System.out.print(val + " ");
    }
        System.out.println();
    // Iterator
        for (Map.Entry<String, Integer> e : map.entrySet()){
            System.out.print(e.getKey());
            System.out.print(e.getValue());
        }
        Set<String> keys = map.keySet();
        for (String key : keys){
            System.out.println(key+" "+map.get(key));
        }
map.remove("China");
        System.out.println(map);
    }
}
