package com.example;

import java.util.Hashtable;

public class hashtable2 {
    public static void main(String[] args) {

        Hashtable<Integer, String> x = new Hashtable<>();

        x.put(101, "dhanu");
        x.put(102, "vishnu");
        x.put(103, "faraz");
 for(Integer Key : x.keySet()){
    System.out.println(Key +x.get(Key));
 }
        System.out.println(x);

  
}
}