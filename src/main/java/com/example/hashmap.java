package com.example;

import java.util.HashMap;

public class hashmap {
    public static void main(String[] args) {

        HashMap<Integer, String> x = new HashMap<>();

        x.put(101, null);
        x.put(null, "siva");
        x.put(null, "faraz");

        for (Integer key : x.keySet()) {
            System.out.println(key + " " + x.get(key));
        }

        System.out.println(x);
    }
}