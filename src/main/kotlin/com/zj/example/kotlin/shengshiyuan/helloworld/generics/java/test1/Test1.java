package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test1;

import java.util.ArrayList;

/**
 * 上界<? extends T>不能往里存，只能往外取
 *
 * CreateTime: 18/1/20  15:44
 *
 * @author 郑炯
 */
public class Test1 {
    public static void main(String[] args) {
        test0();
        test1();
        test2();
        test4();
    }

    private static void test0(){
        Plate<Fruit> p3 = new Plate<>(new Apple());
        p3.set(new Apple());
        p3.set(new Fruit());
    }

    private static void test1(){
        /**
         * 现在我定义一个“水果盘子”，逻辑上水果盘子当然可以装苹果。
         * 但实际上Java编译器不允许这个操作。会报错，“装苹果的盘子”无法转换成“装水果的盘子”。
         * Plate<Apple> cannot be converted to Plate<Fruit>
         *
         * 编译器认为的逻辑是这样的:
         * 苹果 IS-A水果
         * 装苹果的盘子NOT-IS-A装水果的盘子
         * 所以,就算容器里装的东西之间有继承关系, 但容器之间是没有继承关系的。所以我们不可以把Plate<Apple>的引用传递给Plate<Fruit>。
         *
         */
        //打开下面注释就可以看到报错
        //Plate<Fruit> p1 = new Plate<Apple>(new Apple());
        //Plate<Food> p2 = new Plate<Apple>(new Apple());
        //Plate<Apple> p3 = new Plate<Apple>(new Apple());
    }

    /**
     * Plate<？ extends Fruit>和Plate<Apple>最大的区别就是：Plate<？ extends Fruit>是
     * Plate<Fruit>以及Plate<Apple>的父类. 直接的好处就是，我们可以用“苹果盘子”给“水果盘子”赋值了.
     * Plate<? super Fruit> p2和Plate<?> p3也都是new Plate<Fruit>()的f父类
     */
    private static void test2(){
        Plate<? extends Fruit> p1 = new Plate<Apple>(new Apple());
        Plate<? super Fruit> p2 = new Plate<Fruit>(new Apple());//这里后面<>中如果写成Apple是会报错的, 原因看下面p4
        Plate<?> p3 = new Plate<Apple>(new Apple());

        //compile error, 因为? super是下界边界符, 所以后面的<>中的内容要是Fruit或者Fruit的父类才可以
        //Plate<? super Fruit> p4 = new Plate<Apple>(new Apple());
        Plate<? super Fruit> p5 = new Plate<Fruit>(new Apple());
        Plate<? super Fruit> p6 = new Plate<Object>(new Apple());
    }

    private static void test4() {
        ArrayList<? super Food> list1 = new ArrayList<Food>();
        ArrayList<Food> list2 = new ArrayList<Food>();
        ArrayList<Fruit> list4 = new ArrayList<Fruit>();
        ArrayList<? extends Food> list3 = new ArrayList<Food>();
        ArrayList<?> list5 = new ArrayList<>();
        ArrayList<? extends Fruit> list6 = new ArrayList<Fruit>();
        ArrayList<Apple> list7 = new ArrayList<Apple>();

        list1 = list2;//不报错

        //逆变允许set操作, 不允许get操作(除非使用Object来接收)
        list1.add(new Food());
        list1.add(new Fruit());
        list1.add(new Apple());
       // Food food1 = list1.get(0);//error,逆变不允许get操作
        Object food1_1 = list1.get(0);//编译通过,逆变不允许get操作(除非使用Object来接收)

        /**
         * list2.add(new Fruit());这里不报错的原因是因为并不是赋值的操作,
         * 如果下面这样写仍然会编译报错list2 = list4;因为ArrayList<Food>并不是ArrayList<Fruit>的父类型.
         *
         * ArrayList<? extends Fruit>才是ArrayList<Fruit>的父类型,也是ArrayList<Apple>的父类型
         * list6 = list4;//编译通过
         * list6 = list7;//编译通过
         * ArrayList<? extends Food>也是ArrayList<Apple>的父类型:
         * list3 = list7;//编译通过
         */
        //list2 = list4;//compile error
        //list2 = list1;//compile error
        //list2 = list3;//compile error

        list2.add(new Food());
        list2.add(new Fruit());
        list2.add(new Apple());

        //list5.add(new Food());//compile error

        //list3.add(new Food());//compile error
        //list3.add(new Apple());//compile error

        //list6.add(new Apple());//compile error, 协变不允许set, 只允许get
        Fruit fruit6 = list6.get(0);//编译通过, 协变不允许set, 只允许get
    }

    private static void test5() {
        //Plate<？ super Fruit>是Plate<Fruit>的基类，但不是Plate<Apple>的基类。
        Plate<? super Fruit> p1;

        Plate<Fruit> p2 = new Plate<Fruit>(new Fruit());
        Plate<Apple> p3 = new Plate<Apple>(new Apple());

        p1 = p2;
        //重要,Plate<？ super Fruit>是Plate<Fruit>的基类，但不是Plate<Apple>的基类。
        //p1 = p3;//compile error,
    }
}
