package com.zj.example.kotlin.singleton

/**
 * 输出:
 * companion init
 * Demo11 init
 */
fun main(args: Array<String>) {
    Demo11.Companion
}

open class Demo11 private constructor() {

    init {
        println("Demo11 init")
    }

    /**
     * companion object会被编译为Companion静态内部类, 并且
     * 在Demo11中也生成一个静态变量
     */
    companion object {
        init {
            println("companion init")
        }

        /**
         * 该变量会被编译到Demo11中成为静态变量,并且在static代码块中完成初始化
         * Companion中会生成获取该静态变量的get方法
         */
        val demo11 = Demo11()
    }
}


/*
    public class Demo11 {
       @NotNull
       private static final Demo11 demo11;
       public static final Demo11.Companion Companion = new Demo11.Companion((DefaultConstructorMarker)null);

       private Demo11() {
          String var1 = "Demo11 init";
          System.out.println(var1);
       }

       static {
          String var0 = "companion init";
          System.out.println(var0);
          demo11 = new Demo11();
       }


       public static final class Companion {
          @NotNull
          public final Demo11 getDemo11() {
             return Demo11.demo11;
          }

          private Companion() {
          }

          public Companion(DefaultConstructorMarker $constructor_marker) {
             this();
          }
       }
    }


 */