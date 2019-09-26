package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test9;

/**
 * Created by zhengjiong
 * date: 2018/5/21 22:15
 */

//这种既不是协变也不是逆变, 只是声明一个T的类型是Number的子类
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

/**
 * 这种既不是协变也不是逆变, 只是声明一个T的类型是Number的子类
 * @param <T>
 */
class Test2<T extends Number> extends Test1<T> {

}