package DSA_Problem_Code.Excersize;

import java.util.HashMap;
import java.util.Map;

public class EX1 {

    static void main(String[] args) {
        int []arr  = {7,5,3,8,4,3,9};
        int target = 13;
//        // HasMap Array
//        int res = nums[0] + nums[1];
//        System.out.println(res);
//
//        map.put(nums[i])
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for (Integer key : map.keySet()){
            System.out.println(key +"->" +map.get(key));

        }

        // find two no. in an array whose sum equal a target.

        Map<Integer,Integer> tar = new HashMap<>();
        for (int num : arr){
            int complement  = target - num;
            if (map.containsKey(complement)){
                System.out.println(complement+"+"+num+"="+target);
                break;
            }
            map.put(num,1);
        }


        for (int i = 0;i<arr.length;i++){
            for (int j = i+1;j< args.length;j++){
                if (arr[i]+arr[j] ==target){
                    System.out.println(arr[i]+ "+"+arr[j]+"="+target);
                }
            }
        }
        System.out.println();
    }
}
