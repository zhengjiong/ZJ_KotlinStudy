package com.zj.example.kotlin.singleton;

/**
 * CreateTime: 2019/6/24  10:54
 *
 * @author 郑炯
 */


/*

    b
    c
    a

 */
class A1 {
    public static void main(String[] args) {
        new A1();
    }


    public A1() {
        System.out.println("a");
    }

    B b1 = new B();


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