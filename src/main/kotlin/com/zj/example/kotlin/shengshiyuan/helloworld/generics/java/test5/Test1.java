package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test5;

/**
 * Created by zhengjiong
 * date: 2018/2/19 15:08
 */
public class Test1 {


    public static void main(String[] args) {

        //数组默认就支持协变, 不需要用? extends Object
        //直接把一个子类型赋值给一个父类型其实就是协变
        Object[] objs1 = new String[]{"A", "B", "C"};
        objs1[0] = "D";

        /**
         * 这里编译是不会报错的, 运行的时候会报java.lang.ArrayStoreException
         */
        objs1[0] = 1;

        for (Object o : objs1) {
            System.out.println(o);
        }
    }
}
