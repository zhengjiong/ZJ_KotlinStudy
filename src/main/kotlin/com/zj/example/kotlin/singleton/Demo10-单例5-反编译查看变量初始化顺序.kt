package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  15:10
 * @author 郑炯
 */


/**
 * 输出:
 * child init
 */
fun main(args: Array<String>) {
    /**
     * Demo10的init方法不会被执行
     */
    Demo10.Instance
}

open class Demo10 private constructor() {
    /**
     * Demo10的init方法不会被执行
     */
    init {
        println("Demo10 init")
    }

    /**
     * Instance会被编译成static final的静态内部类,
     * 生成一个static代码块调用自身的构造方法,
     * 构造方法会先调用父类的构造, 然后在把自己的实例保存在自身的静态变量中.
     */
    object Instance {
        //init方法会被编译到构造方法中
        init {
            println("child init")
        }
    }
}


/*
    public class Demo10 {
       private Demo10() {
          String var1 = "Demo10 init";
          System.out.println(var1);
       }

       public static final class Instance {
          public static final Demo10.Instance INSTANCE;

          private Instance() {
             INSTANCE = (Demo10.Instance)this;
             String var1 = "child init";
             System.out.println(var1);
          }

          static {
             new Demo10.Instance();
          }
       }
    }


 */