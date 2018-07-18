package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test8;

/**
 * CreateTime: 18/1/20  15:43
 *
 * @author 郑炯
 */
public class Plate<T> {
    private T item;

    public Plate() {
    }

    public Plate(T t) {
        item = t;
    }

    public void set(T t) {
        item = t;
    }

    public T get() {
        return item;
    }

    public void add(T t) {

    }

    public void addFood(T t) {
    }
}
