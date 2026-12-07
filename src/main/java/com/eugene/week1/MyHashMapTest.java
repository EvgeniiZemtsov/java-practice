package com.eugene.week1;

public class MyHashMapTest {
    public static void main(String[] args) {
        MyHashMap<String, String> map = new MyHashMap<>(2);

        map.put("first", "firstVal");
        map.put("second", "secondVal");

        map.put("first", "firstNewValue");

        System.out.println(map.get("second"));
        System.out.println(map.get("first"));
        System.out.println(map.get("third"));
    }
}
