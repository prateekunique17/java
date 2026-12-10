package day9_java;

import java.util.*;
public class list {
		public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println("add(): " + list);

       
        list.add(1, 15);
        System.out.println("add(index, element): " + list);

        
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(50);
        list2.add(60);
        list.addAll(list2);
        System.out.println("addAll(): " + list);

        
        System.out.println("get(2): " + list.get(2));

        
        list.set(0, 5);
        System.out.println("set(): " + list);

       
        System.out.println("size(): " + list.size());

        
        System.out.println("contains(20): " + list.contains(20));

        
        list.add(20);
        System.out.println("indexOf(20): " + list.indexOf(20));

       
        System.out.println("lastIndexOf(20): " + list.lastIndexOf(20));

        
        System.out.println("isEmpty(): " + list.isEmpty());

        
        list.remove(0);
        System.out.println("remove(index): " + list);

        
        list.remove(Integer.valueOf(30));
        System.out.println("remove(value): " + list);

        
        list.removeAll(list2);
        System.out.println("removeAll(): " + list);

        /
        list.add(20);
        list.add(25);
        list.add(35);
        list.add(45);

        
        ArrayList<Integer> common = new ArrayList<>();
        common.add(20);
        common.add(35);
        list.retainAll(common);
        System.out.println("retainAll(): " + list);

        
        System.out.println("containsAll(): " + list.containsAll(common));

        
        list.clear();
        System.out.println("clear(): " + list);

        
        list.add(40);
        list.add(10);
        list.add(30);
        list.add(20);
        list.add(10);

        Collections.sort(list);
        System.out.println("sorted list: " + list);

 
        Collections.reverse(list);
        System.out.println("reverse list: " + list);


        System.out.println("max in list: " + Collections.max(list));

        
        System.out.println("min in list: " + Collections.min(list));


        System.out.println("frequency of 10 is " +
                           Collections.frequency(list, 10));

        
        System.out.println("subList(): " + list.subList(1, 4));

        
        Object[] arr = list.toArray();
        System.out.print("toArray(): ");
        for (Object x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();

        ArrayList<Integer> copy =(ArrayList<Integer>) list.clone();
        System.out.println("clone(): " + copy);

        list.trimToSize();

//        // 31. listIterator() - Traverse in both directions
//        java.util.ListIterator<Integer> li = list.listIterator();
//        
//        
//        
//        System.out.print("listIterator forward: ");
//        while (li.hasNext()) {
//            System.out.print(li.next() + " ");
//        }
//        System.out.println();
//        
//        
//        
//        System.out.print("listIterator backward: ");
//        while (li.hasPrevious()) {
//            System.out.print(li.previous() + " ");
//        }
//        System.out.println();
//        
//        
//        
//        
//        ArrayList<Integer> another = new ArrayList<>(list);
//        System.out.println("equals(): " + list.equals(another));

       
    }
}

