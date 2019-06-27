package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  15:10
 * @author 郑炯
 */


fun main(args: Array<String>) {
    Demo7.Companion
}

/*
    public final class Demo7 {
       public static final Demo7.Companion Companion = new Demo7.Companion((DefaultConstructorMarker)null);

       private Demo7() {
          String var1 = "Demo7 init";
          System.out.println(var1);
       }

       static {
          String var0 = "companion init 1";
          System.out.println(var0);
       }


       public static final class Companion {
          private Companion() {
          }

          public Companion(DefaultConstructorMarker $constructor_marker) {
             this();
          }
       }
    }



 */
class Demo7 private constructor() {
    /**
     * Demo7的init会被编译到构造方法当中
     */
    init {
        println("Demo7 init")
    }
    companion object {
        /**
         * companion中的init方法会被编译到Demo7中的static方法中
         */
        init {
            println("companion init 1")
        }
    }
}

