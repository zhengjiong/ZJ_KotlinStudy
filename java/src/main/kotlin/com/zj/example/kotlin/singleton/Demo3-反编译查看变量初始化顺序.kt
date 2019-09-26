package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  15:10
 * @author 郑炯
 */


/*
    因为Instance继承至Singleton2, 所以肯定会首先执行父类的构造方法(init会被编译到父类的构造方法当中)

    输出结果:
    Singleton2 init
    Instance init

 */
fun main(args: Array<String>) {
    Singleton2.Instance
}

/*
    反编译结果:
    public static final class Instance extends Singleton2 {
      public static final Singleton2.Instance INSTANCE;

      private Instance() {
         super((DefaultConstructorMarker)null);
         INSTANCE = (Singleton2.Instance)this;
         String var1 = "Instance init";
         System.out.println(var1);
      }

      static {
         new Singleton2.Instance();
      }
   }
 */
open class Singleton2 constructor() {

    init {
        println("Singleton2 init")
    }


    object Instance : Singleton2() {
        init {
            println("Instance init")
        }
    }


}

object Instance2 : Singleton2() {
    init {
        println("Instance init")
    }
}