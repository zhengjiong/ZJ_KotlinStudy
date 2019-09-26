package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  15:10
 * @author 郑炯
 */


/**
 * 输出:
 * Demo9 init
 * child init
 */
fun main(args: Array<String>) {
    Demo9.Instance
}

open class Demo9 private constructor() {

    init {
        println("Demo9 init")
    }

    /**
     * Instance会被编译成static final的静态内部类并继承于Demo9,
     * 生成一个static代码块,类初始化的时候会执行static块调用自身的构造方法,
     * 构造方法会先调用父类的构造, 然后在把自己的实例保存在自身的静态变量中.
     */
    object Instance : Demo9() {
        /**
         * 编译在Instance的构造方法中, 构造方法会先调用父类构造方法
         */
        init {
            println("child init")
        }
    }
}

/*
    public class Demo9 {
       private Demo9() {
          String var1 = "Demo9 init";
          System.out.println(var1);
       }

       public Demo9(DefaultConstructorMarker $constructor_marker) {
          this();
       }

       public static final class Instance extends Demo9 {
          public static final Demo9.Instance INSTANCE;

          private Instance() {
             super((DefaultConstructorMarker)null);
             INSTANCE = (Demo9.Instance)this;
             String var1 = "child init";
             System.out.println(var1);
          }

          static {
             new Demo9.Instance();
          }
       }
    }


 */