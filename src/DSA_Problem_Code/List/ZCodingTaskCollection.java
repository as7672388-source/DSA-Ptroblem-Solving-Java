package DSA_Problem_Code.List;

import java.util.*;

public class ZCodingTaskCollection {
    static void main(String[] args) {

        //1. Traverse ArrayList using Iterator
        List<String>  stri = new ArrayList<>();

        stri.add("Happy");
        stri.add("Unhappy");
        stri.add("bad");
        System.out.println(stri);

        Iterator<String> itr = stri.iterator();
        while (itr.hasNext()){
            System.out.println(itr.next()+" ");


            //2. Remove Duplicate Elements
            List<Integer>  list  = Arrays.asList(1,2,3,4,1,3,5,2,5,3,67,4,3);
            Collections.sort(list);
            System.out.println(list);
            Set<Integer> set = new HashSet<>(list);

            System.out.println(set);


            // 3. Sort ArrayList
            List<Integer> list1 = new ArrayList<>();
            list1.add(435);
            list1.add(95);
            list1.add(43435);
            list1.add(43543);

            System.out.println(list1);

            Collections.sort(list1);
            System.out.println(list1);

            //4. Reverse List

            List<String> lData  = new ArrayList<>();

            lData.add("RamS");
            lData.add("lave");
            lData.add("kush");
            lData.add("kundra");
            lData.add("mundra");
            System.out.println(lData);

         Collections.reverse(lData);
            System.out.println(lData);

            //5. Shuffle List
            Collections.shuffle(lData);

            System.out.println(lData);

          int max =  Collections.max(list1);
            System.out.println(list1);
            System.out.println(max);

            //8. Frequency of Element

            List<String> sData = new ArrayList<>();

            sData.add("rams");
            sData.add("anuj");
            sData.add("anuj");
            sData.add("bharat");
            sData.add("radius");
            sData.add("ruko");

            System.out.println(Collections.frequency(sData,"anuj"));
            //System.out.println(sData);

      List<String> sData2 = Arrays.asList("rams","anuj","Niraj","Bharat","aaaa");
            System.out.println(Collections.frequency(sData2,"aaaa"));
            Collections.shuffle(sData2);
            System.out.println(sData2);

            List<Integer> inte = Arrays.asList(1,2,3,4,5,6,7,8,9);
            System.out.println(inte);
            Collections.shuffle(inte);
            System.out.println(inte);
        }
    }
}
