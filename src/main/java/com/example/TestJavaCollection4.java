package com.example;
import java.util.ArrayList;

public class TestJavaCollection4 {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("100");
        list.add("200");
        list.add("300");
        list.add("400");

        for (String k : list) {
            System.out.println(k);
        }
    }
}