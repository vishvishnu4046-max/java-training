package com.example;

import java.util.ArrayList;
import java.util.Iterator;

public class TestJavaCollection2 {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("100");
        list.add("200");
        list.add("300");
        list.add("400");

        Iterator<String> itr = list.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        list.set(3, "20");

        System.out.println("after modified");
        System.out.println(list);
    }
}