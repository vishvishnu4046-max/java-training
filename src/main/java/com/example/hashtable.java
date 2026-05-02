package com.example;

import java.util.Hashtable;

public class hashtable {
    public static void main(String[] args) {

        Hashtable<Integer, String> x = new Hashtable<>();

        x.put(101, "dhanu");
        x.put(102, "vishnu");
        x.put(103, "faraz");

        System.out.println(x);
    }
}