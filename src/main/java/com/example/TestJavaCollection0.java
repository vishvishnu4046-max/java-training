package com.example;
import java.util.*;
import java.util.ArrayList;
import java.util.Iterator;

public class TestJavaCollection0 {
    public static void main(String[] args) {
    ArrayList<String> list = new ArrayList<>();
    list.add("ravi");
    list.add("vijay");
    list.add("ravi");
    list.add("ajay");
    Iterator itr = list.iterator();
    while(itr.hasNext()){
        System.out.println(itr.next());
    }
    }
}