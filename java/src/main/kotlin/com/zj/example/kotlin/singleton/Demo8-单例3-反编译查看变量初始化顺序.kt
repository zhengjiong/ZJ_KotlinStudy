package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  15:10
 * @author 郑炯
 */


fun main(args: Array<String>) {
    Demo8.Companion
}


class Demo8 private constructor() {

    /**
     * companion会在Demo8类初始化的时候初始化
     */
    companion object {
        //a会被编译在Demo8中形成private static 变量
        var a = "a"

        /**
         * companion中的init方法会被编译成Demo8的static block
         */
        init {
            println("companion init 1")
        }

        //b会被编译在Demo8中形成private static final变量
        val b = "b"

        @JvmField
        val c = "c"

        //@JvmStatic没有意义, 最后编译出来和val d = "d"一样
        @JvmStatic
        val d = "d"

        //和@JvmField的唯一区别是c会在static block中赋值
        const val e = "e"
    }
}


/*
    public final class Demo8 {
       @NotNull
       private static String a = "a";
       @NotNull
       private static final String b = "b";
       @JvmField
       @NotNull
       public static final String c = "c";
       @NotNull
       private static final String d = "d";
       @NotNull
       public static final String e = "e";
       public static final Demo8.Companion Companion = new Demo8.Companion((DefaultConstructorMarker)null);

       static {
          String var0 = "companion init 1";
          System.out.println(var0);
          b = "b";
          c = "c";
          d = "d";
       }

       public static final String getD() {
          return Companion.getD();
       }

       public static final class Companion {
          @NotNull
          public final String getA() {
             return Demo8.a;
          }

          public final void setA(@NotNull String var1) {
             Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
             Demo8.a = var1;
          }

          @NotNull
          public final String getB() {
             return Demo8.b;
          }

          @JvmStatic
          public static void d$annotations() {
          }

          @NotNull
          public final String getD() {
             return Demo8.d;
          }

          private Companion() {
          }


          public Companion(DefaultConstructorMarker $constructor_marker) {
             this();
          }
       }
    }



 */