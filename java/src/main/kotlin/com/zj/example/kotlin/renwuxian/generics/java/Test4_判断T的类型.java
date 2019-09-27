package com.zj.example.kotlin.renwuxian.generics.java;

/**
 * CreateTime:2019-09-27  17:22
 *
 * @author 郑炯
 * @version 1.0
 */

/**
 * 在类型擦除过程中，Java 编译器擦除所有类型参数，如果类型参数有界，
 * 则用它的第一个边界替换每个参数，如果没有边界则用 Object 替换
 */
class Test4 {
    <T> void printTypeMatch(Object obj) {
        //java是不允许这样判断类型的, 因为T只是个标识, 编译后将会擦除
        /*if (obj instanceof T) { //error,
            System.out.println(obj.getClass());
        }*/
    }
}
