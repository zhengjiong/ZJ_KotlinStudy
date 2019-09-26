package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  15:10
 * @author 郑炯
 */

fun main(args: Array<String>) {
    Singleton1.instance
}

/**
 * A init
 * companion init1
 * init
 * instance also
 * companion init2
 * A init
 * a2 slso
 */
class Singleton1 private constructor() {

    init {
        println("init")
    }

    /*
     companion object的init方法和变量初始化反编译成java后会出现在Singleton1的static{}静态代码块中,并且按照声明的顺序执行,如下:
       private Singleton1() {
          String var1 = "init";
          System.out.println(var1);
       }

       static {
          String var0 = "companion init1";
          System.out.println(var0);
          Singleton1 var4 = new Singleton1();
          String var2 = "instance also";
          System.out.println(var2);
          instance = var4;
          var0 = "companion init2";
          System.out.println(var0);
          Singleton1.A var5 = new Singleton1.A();
          var2 = "a2 slso";
          System.out.println(var2);
          a2 = var5;
       }
     */
    companion object {
        var a1 = A()

        init {
            println("companion iit1")
        }

        val instance: Singleton1 = Singleton1().also { println("instance also") }

        init {
            println("companion init2")
        }

        var a2 = A().also { println("a2 slso") }
    }

    class A() {
        init {
            println("A init")
        }
    }
}