package com.example;
import java.util.ArrayList;

public class TestJavaCollection3 {
    public static void main(String[] args) {

        int i;

        ArrayList<String> list = new ArrayList<>();
        list.add("100");
        list.add("200");
        list.add("300");
        list.add("400");

        for (i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}