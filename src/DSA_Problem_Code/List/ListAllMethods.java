package DSA_Problem_Code.List;

import java.util.*;

public class ListAllMethods {

    static void main(String[] args) {

  //   Create List

        List<String> list = new ArrayList<>();
        //program me use hue methods:
        //add()
       list.add("abhay");
       list.add("rams");
       list.add("prakash");
       list.add("aman");
       list.add("ankit");
        System.out.println("print list"+list);

        //add(index, element)
        list.add(1,"akshay");
        System.out.println("List"+list);

        //get()  = fetch name with Index;
        System.out.println(list.get(1));

        //set() = set using with index current value replace by new;
        list.set(0,"atharva");
        System.out.println("print set() list" + list);

        //remove(index)
        System.out.println("remove valve " +list.remove(3));

        //remove(object)
        System.out.println("remove with object data =  " +list.remove("akshay"));

        //size()
        System.out.println("list  size = " +list.size());


        //contains() = use if value present are not;
        System.out.println(list.contains("Rams"));

        //isEmpty()
        System.out.println("List is Empty"+list.isEmpty());

        //indexOf()
        System.out.println("indexOf = "+list.indexOf("atharva"));

        //lastIndexOf()
        System.out.println("last IndexOf = "+list.lastIndexOf("rams"));

        //addAll()
        List<String> list2 = new ArrayList<>();
        list2.add("chhotu");
        list2.add("prable");
        list.addAll(list2);
        System.out.println("addALL list data = "+list);

        //containsAll()
        System.out.println("Contains all data = "+list.containsAll(list2));

        //removeAll()
        list.removeAll(list2);
        System.out.println("remove all ");

        //retainAll()
        List<String> retains = new ArrayList<>();
        retains.add("ram");
        list.retainAll(retains);
        System.out.println("retain all"+list);

        //clear()
        list.clear();
        System.out.println(list);
        //  Again add data
        list.add("java");
        list.add("html");
        list.add("CSS");
        list.add("javaScript");
        list.add("React");

        //iterator()
        System.out.println("Using Itereter");

        Iterator<String> itr = list.iterator();

        while (itr.hasNext()){
            System.out.println(itr.next()+" ll");
        }


        //forEach()
        System.out.println("for EachFunction");
        list.forEach(System.out :: println);

        //subList() = use of achive data present in middle in index;
        System.out.println(list.subList(1,5));

        //toArray()
        Object[] arr= list.toArray();
        System.out.println("print arr = "+ Arrays.toString(arr));

        //Collections.sort()
        Collections.sort(list);
        System.out.println("sort() = "+list);

        //Collections.reverse()
        Collections.reverse(list);
        System.out.println("revers = " +list);

        //Collections.shuffle()
        Collections.shuffle(list);
        System.out.println("Suffle() =" +list);

        //Collections.max()

      System.out.println(Collections.max(list));
//
 //        Collections.min()
        Collections.min(list);
        System.out.println(Collections.min(list) );
    }
}
