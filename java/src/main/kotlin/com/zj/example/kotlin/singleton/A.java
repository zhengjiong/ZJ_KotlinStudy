package com.zj.example.kotlin.singleton;

/**
 * CreateTime: 2019/6/24  10:54
 *
 * @author 郑炯
 */


/*

    c
    b
    c
    a


 */
class A1 {
    public static void main(String[] args) {
        new A1();
        //A1.print();
    }


    public A1() {
        System.out.println("a");
    }
    //会在构造方法执行前执行
    B b1 = new B();

    //会在类初始化的时候执行
    static C c1 = new C();

    public static void print() {
        System.out.println("A1 print");
    }
}

class B {
    C c;

    B() {
        System.out.println("b");
        this.c = new C();
    }
}

class C {
    C() {
        System.out.println("c ");
    }
}