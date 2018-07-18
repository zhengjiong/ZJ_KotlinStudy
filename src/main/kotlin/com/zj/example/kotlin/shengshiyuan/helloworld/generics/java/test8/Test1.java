package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test8;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * CreateTime: 18/7/18  13:11
 *
 * @author 郑炯
 */
public class Test1 {

    public static void main(String[] args) {
        test5(new BiFunction<Plate<Number>, Plate, Plate<Integer>>() {
            @Override
            public Plate<Integer> apply(Plate<Number> observable, Plate observer) throws Exception {
                return null;
            }
        });

        test6(new BiFunction<Plate<Number>, Plate, Plate<Integer>>() {
            @Override
            public Plate<Integer> apply(Plate<Number> observable, Plate observer) throws Exception {
                return null;
            }
        });

        test7(new BiFunction<Plate, Plate, Plate<Integer>>() {
            @Override
            public Plate<Integer> apply(Plate observable, Plate observer) throws Exception {
                return null;
            }
        });


        List<? super Integer> list1 = new ArrayList<Number>();
        test1(new ArrayList<Integer>());            //success
        //test1(new ArrayList<Number>());           //error

        test2(new ArrayList<List>());               //success
        //test2(new ArrayList<ArrayList>());        //error
        test3(new ArrayList<ArrayList>());          //success
        test3(new ArrayList<LinkedList>());         //success

        /**
         * test3方法传入的反省参数要求是List<? extends List>,
         * 内部泛型必须是List的子类型,LinkedList<String>>是List的子类型所有报错.
         */
        test3(new ArrayList<LinkedList<String>>()); //success
        List test3List = new LinkedList<String>();  //success
        Object object = test3List.get(0);
        test3List.add(1);

        test4(new ArrayList<Object>());             //success
        test4(new ArrayList<List>());               //success
        //test4(new ArrayList<ArrayList>());          //error


        /**
         * test4方法传入的泛型参数要求是List<? super List>,内部泛型必须是List的父类型,
         * Object和List是List的父类型,所以不报错,
         * 但是ArrayList或者List<Object>并不是List的父类,所以报错!
         */
        test4(new ArrayList<List<Object>>());       //error
        test4(new ArrayList<Object>());             //success

        test41(new ArrayList<Plate>());
        test41(new ArrayList<Plate<Apple>>());

        ArrayList<Plate<? super Apple>> list41 = new ArrayList<Plate<Fruit>>();           //
        ArrayList<? super Plate<? super Apple>> list42 = new ArrayList<Plate<Fruit>>();     //
        ArrayList<? super Plate<? super Apple>> list421 = new ArrayList<Plate<Apple>>();    //
        ArrayList<? extends Plate<? super Apple>> list43 = new ArrayList<Plate<Fruit>>();   //
        ArrayList<? extends Plate<? extends Apple>> list431 = new ArrayList<Plate<Apple>>();//
        ArrayList<? extends Plate> list432 = new ArrayList<Plate<Apple>>();                 //
        ArrayList<? super Plate> list433 = new ArrayList<Plate<Apple>>();                   //

        Plate<? super Apple> plate41 = new Plate<Fruit>();//
        Plate<? extends Fruit> plate42 = new Plate<Apple>();

        Plate<Apple> plate1 = new Plate();
        Plate<? extends Apple> plate2=new Plate<Apple>();
        Plate<? super Apple> plate3=new Plate<Apple>();

    }

    public static void test1(List<Integer> consumer) {
    }

    public static void test2(List<List> consumer) {
    }

    public static void test3(List<? extends List> consumer) {
    }

    public static void test4(List<? super List> consumer) {
    }

    public static void test41(List<? super Plate> consumer) {
    }

    public static void test5(
            BiFunction<? super Plate<Number>, ? super Plate, ? extends Plate> onObservableSubscribe) {
    }

    public static void test6(
            BiFunction<? super Plate<Number>, ? super Plate, ? extends Plate> onObservableSubscribe) {

    }

    public static void test7(
            BiFunction<? super Plate, ? super Plate, ? extends Plate> onObservableSubscribe) {
    }

}
