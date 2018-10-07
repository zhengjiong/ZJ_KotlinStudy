package com.zj.example.kotlin.shengshiyuan.helloworld.java

/**
 * Created by zhengjiong
 * date: 2018/10/7 20:53
 */

fun main(vararg args: String) {
    /**
     * Kotlin中直接调用属性名字后者方法名就可以了, 不需要写类名而且也找不到这个类(HelloKotlin75Kt)
     * 在java中调用需要这样:HelloKotlin75Kt.getStr1();
     * 在java中调用的方式看:HelloKotlin75Java,
     */
    str1
    test1()
    HelloKotlin75.str2
    HelloKotlin75.test2()

}

//包级别的方法, 会在文件名+Kt的class中生成该静态方法
fun test1() {
    println("test1")
}

//包级别的变量 ,会在文件名+Kt的class中生成该静态变量
var str1: String = "zj"

class HelloKotlin75 {
    companion object {
        @JvmStatic
        fun test2() {
            println("test2")
        }

        @JvmStatic
        var str2: String = "zj"
    }
}
/*
HelloKotlin75Kt是由文件名+Kt生成的,如果在文件中定义方法或者属性就会生成该类
public final class HelloKotlin75Kt {
    @NotNull
    private static String str1 = "zj";

    public static final void test1() {
        String var0 = "test1";
        System.out.println(var0);
    }

    @NotNull
    public static final String getStr1() {
        return str1;
    }

    public static final void setStr1(@NotNull String var0) {
        Intrinsics.checkParameterIsNotNull(var0, "<set-?>");
        str1 = var0;
    }
}*/

/*

public final class HelloKotlin75 {
    @NotNull
    private static String str2 = "zj";
    public static final HelloKotlin75.Companion Companion = new HelloKotlin75.Companion((DefaultConstructorMarker)null);

    @JvmStatic
    public static final void test2() {
        Companion.test2();
    }

    @NotNull
    public static final String getStr2() {
        return Companion.getStr2();
    }

    public static final void setStr2(@NotNull String var0) {
        Intrinsics.checkParameterIsNotNull(var0, "<set-?>");
        Companion.setStr2(var0);
    }


    public static final class Companion {
        @JvmStatic
        public final void test2() {
            String var1 = "test2";
            System.out.println(var1);
        }


        @JvmStatic
        public static void str2$annotations() {
        }

        @NotNull
        public final String getStr2() {
            return HelloKotlin75.str2;
        }

        public final void setStr2(@NotNull String var1) {
            Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
            HelloKotlin75.str2 = var1;
        }

        private Companion() {
        }

        // $FF: synthetic method
        public Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}
*/
