package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test7;

import java.util.HashMap;

/**
 * CreateTime: 18/5/25  16:49
 *
 * @author 郑炯
 */
public class Test2 {
    static class People {
        public String name;

        public People(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            System.out.println("equals");
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;

            People people = (People) o;

            return name != null ? name.equals(people.name) : people.name == null;
        }

        @Override
        public int hashCode() {
            System.out.println("hashCode");
            return name != null ? name.hashCode() : 0;
        }
    }

    public static void main(String[] args) {
        People p1 = new People("p1");
        People p2 = new People("p1");

        HashMap<People, String> hashMap1 = new HashMap<>();

        hashMap1.put(p1, "p1");
        hashMap1.put(p2, "p2");

        System.out.println(hashMap1.size());
    }
}
