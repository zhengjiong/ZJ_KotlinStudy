package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test3;

/**
 * 1.有界通配符: <? extends T>, <? super T>
 * 2.无界通配符: <?>
 * 3.类型参数:   <T>
 *
 * 下界通配符<? super T>不影响往里存，但往外取只能放在Object对象里
 *
 * 最后看一下什么是PECS（Producer Extends Consumer Super）原则，已经很好理解了：
 * 1.频繁往外读取内容的，适合用上界Extends。
 * 2.经常往里插入的，适合用下界Super。
 *
 * Created by zhengjiong
 * date: 2018/1/21 22:23
 */
public class Test1 {

    public static void main(String[] args) {
        test1();
        test2();
    }

    private static void test1() {
        Plate<? super Fruit> p;

        Plate<Fruit> p1 = new Plate<Fruit>(new Fruit());
        Plate<Fruit> p2 = new Plate<Fruit>(new Apple());
        Plate<Apple> p3 = new Plate<Apple>(new Apple());

        p = p1;
        p = p2;

        /**
         * 重要:
         * 因为Plate<? super Fruit> p 不是Plate<Apple>的父类, 而是
         * new Plate<Fruit>的父类
         */
        //p = p3;//compile error

    }

    //下界<? super T>不影响往里存，但往外取只能放在Object对象里
    private static void test2() {
        Plate<? super Fruit> p1 = new Plate<Fruit>(new Fruit());
        p1.set(new Fruit());

        /**
         * 重要:要理解这里为什么可以set Apple.
         */

        p1.set(new Apple());

        //下界<? super T>不影响往里存，但往外取只能放在Object对象里
        //Fruit fruit = p1.get();//compile error
        Object fruit2 = p1.get();
    }
}
