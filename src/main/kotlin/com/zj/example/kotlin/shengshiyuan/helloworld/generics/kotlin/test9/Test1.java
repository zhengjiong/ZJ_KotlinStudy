package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test9;

/**
 * Created by zhengjiong
 * date: 2018/5/21 22:15
 */
public class Test1<T extends Number> {
    private T t;

    //这里也可以证明不是协变, 因为进行了写入操作
    void setT(T t) {
        this.t = t;
    }

    T getT() {
        return t;
    }
}

class Test2<T extends Number> extends Test1<T> {

}