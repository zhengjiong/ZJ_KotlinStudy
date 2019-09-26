package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test1;

import java.util.ArrayList;
import java.util.Arrays;

/**
 *
 * 1.有界通配符: <? extends T>, <? super T>
 * 2.无界通配符: <?>
 * 3.类型参数:   <T>
 *
 *
 * 上界通配符<? extends T>不能往里存，只能往外取
 *
 * 最后看一下什么是PECS（Producer Extends Consumer Super）原则，已经很好理解了：
 * 1.频繁往外读取内容的，适合用上界Extends。
 * 2.经常往里插入的，适合用下界Super。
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
        test3();
        test4();
    }

    private static void test0() {
        /**
         * 没有使用泛型通配符和边界, 可以设置Fruit的子类进去
         */
        Plate<Fruit> p1 = new Plate<Fruit>(new Apple());
        p1.set(new Apple());
        p1.set(new Fruit());
    }

    private static void test1() {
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
        //Plate<Fruit> p1 = new Plate<Apple>(new Apple());      //error
        //Plate<Food> p2 = new Plate<Apple>(new Apple());       //error
        //Plate<Apple> p3 = new Plate<Apple>(new Apple());      //error

        Plate<Fruit> p4 = new Plate<Fruit>(new Apple());//success, 这里正确是因为把子类赋值给父类本来就是正确的
    }

    /**
     * Plate<？ extends Fruit>和Plate<Apple>最大的区别就是：
     * Plate<？ extends Fruit>是Plate<Fruit>以及Plate<Apple>的父类.
     * 直接的好处就是，我们可以用“苹果盘子”给“水果盘子”赋值了.
     * Plate<? super Fruit> p2和Plate<?> p3也都是new Plate<Fruit>()的父类
     */
    private static void test2() {
        Plate<? extends Fruit> p0 = new Plate<Fruit>(new Apple());//success
        Plate<? extends Fruit> p1 = new Plate<Apple>(new Apple());//success

        /**
         * 这里p2可以使用Apple是因为发生了隐式转换,其实相当于:p21。
         * p2后面的<>里面如果写成Apple是会报错的, 因为p2中只能存放Fruit本身和它的父类, 看下面p4。
         */
        Plate<? super Fruit> p2 = new Plate<Fruit>(new Apple());//success,
        Plate<? super Fruit> p21 = new Plate<Fruit>((Fruit) (new Apple()));//success, Apple被转换层了Fruit
        Plate<? super Fruit> p22 = new Plate<Food>(new Food());//success

        Plate<?> p3 = new Plate<Apple>(new Apple());            //success

        //p4 compile error, 因为? super是下界边界符, 所以后面的<>中的内容要是Fruit或者Fruit的父类才可以
        //Plate<? super Fruit> p4 = new Plate<Apple>(new Apple());//compile error
        Plate<? super Fruit> p5 = new Plate<Object>(new Apple());//success
    }

    private static void test3() {
        ArrayList<? super Food> list1 = new ArrayList<>();
        ArrayList<Food> list2 = new ArrayList<Food>();
        ArrayList<Fruit> list4 = new ArrayList<Fruit>();
        ArrayList<? extends Food> list3 = new ArrayList<>();
        ArrayList<?> list5 = new ArrayList<>();
        ArrayList<? extends Fruit> list6 = new ArrayList<>();
        ArrayList<Apple> list7 = new ArrayList<Apple>();
        ArrayList<Object> list9 = new ArrayList<Object>();
        ArrayList<? super Fruit> list10 = new ArrayList<>();

        //list5.add(new Object())//error

        /**
         * 协变只可以通过构造函数set进值
         */
        ArrayList<? extends Food> list8 = new ArrayList<Food>(Arrays.asList(new Food(), new Fruit(), new Apple()));
        //list8.add(new Food());//error,协变不允许set操作

        list1 = list2;    //success, ArrayList<? super Food>是ArrayList<Food>的父类
        //list1 = list7;  //error, 逆变只能父类型赋值给子类型
        //list1 = list10; //error, 逆变只能父类型赋值给子类型
        list1 = list9;    //success, 逆变只能父类型赋值给子类型
        list10 = list1;   //success, 逆变只能父类型赋值给子类型

        list3 = list6;  //success, 协变只能父类型赋值给子类型
        //list6 = list3;  //error

        /**
         * 重要:
         * ? super(逆变)只允许set操作, 不允许get操作(除非使用Object来接收), 因为不知道取出来的对象是
         * 什么类型, 所以只能用Object来接收。
         */
        list1.add(new Food());
        list1.add(new Fruit());
        list1.add(new Apple());
        //list1.add(new Object());    //error, 这样是错误的,但是可以list1 = list9;
        list1 = list9;  //success
        // Food food1 = list1.get(0);//error,逆变不允许get操作
        Object food1_1 = list1.get(0);//success,逆变不允许get操作(除非使用Object来接收)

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

        list2.add(new Food());//success
        list2.add(new Fruit());//success
        list2.add(new Apple());//success

        //list5.add(new Food());//compile error

        //list3.add(new Food());//compile error
        //list3.add(new Apple());//compile error
        list3.set(0, null);   //success, 协变可以set(null), 不可以set其他变量

        //list6.add(new Apple());//compile error, 协变不允许set, 只允许get
        Fruit fruit6 = list6.get(0);//编译通过, 协变不允许set, 只允许get
    }

    private static void test4() {
        //Plate<？ super Fruit>是Plate<Fruit>的基类，但不是Plate<Apple>的基类。
        Plate<? super Fruit> p1;

        Plate<Fruit> p2 = new Plate<Fruit>(new Fruit());
        Plate<Apple> p3 = new Plate<Apple>(new Apple());

        p1 = p2;
        //重要,Plate<？ super Fruit>是Plate<Fruit>的基类，但不是Plate<Apple>的基类。
        //p1 = p3;//compile error,
    }
}
