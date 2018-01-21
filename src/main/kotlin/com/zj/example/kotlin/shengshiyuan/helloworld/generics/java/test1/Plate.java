package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test1;

/**
 * CreateTime: 18/1/20  15:43
 *
 * @author 郑炯
 */
public class Plate<T> {
    private T item;

    public Plate(T t) {
        item = t;
    }



    public void set(T t) {
        item = t;
    }

    public T get(){
        return item;
    }

    public void add(T t){

    }

    public T plate2(T t) {
        return item;
    }
}
