package DSA_Problem_Code;

import java.util.HashMap;
import java.util.*;

public class HashMajorityElem {
    // Given an Integer of size n, find allelements that appear(accurance/frequency) more than | n/3 |times
    // nums [] = {1,3,2,5,1,3,1,5,1};

    public static void majorityElement(int nums[])
    {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for (int i=0;i<n;i++){
            if (map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i]));
            }else {
           //     map.put(nums[i],value:1);
            }
        }
        for (int key : map.keySet()){
            if (map.get(key) > n/3){
                System.out.println(key);
            }
        }
    }
    }
