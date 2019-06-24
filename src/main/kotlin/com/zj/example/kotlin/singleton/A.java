package com.zj.example.kotlin.singleton;

/**
 * CreateTime: 2019/6/24  10:54
 *
 * @author 郑炯
 */
public class A {
    C c = new C();
}

class B {
    C c;

    B() {
        this.c = new C();
    }
}

class C {

}