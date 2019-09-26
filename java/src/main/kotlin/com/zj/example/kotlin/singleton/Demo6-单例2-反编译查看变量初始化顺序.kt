package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  15:10
 * @author 郑炯
 */


/*
    Holder init
    Demo62 init
    also 1
    also 2
 */
fun main(args: Array<String>) {
    /**
     * 当执行到Demo62的时候会去执行Demo62的static变量和static block,
     * 首先Companion(),然后Demo62.Holder的static block
     */
    Demo62.instance
}

/*


 */
class Demo62 private constructor() {
    init {
        println("Demo62 init")
    }

    companion object {
        val instance = Holder.also { println("also 1") }.demo62.also { println("also 2") }
    }

    object Holder {
        init {
            println("Holder init")
        }

        val demo62 = Demo62()
    }
}

/*
    public final class Demo62 {
       @NotNull
       private static final Demo62 instance;
       public static final Demo62.Companion Companion = new Demo62.Companion((DefaultConstructorMarker)null);

       private Demo62() {
       }

       static {
          instance = Demo62.Holder.INSTANCE.getDemo62();
       }

       public Demo62(DefaultConstructorMarker $constructor_marker) {
          this();
       }


       public static final class Holder {

          private static final Demo62 demo62;
          public static final Demo62.Holder INSTANCE;


          public final Demo62 getDemo62() {
             return demo62;
          }

          private Holder() {
             INSTANCE = (Demo62.Holder)this;
             demo62 = new Demo62((DefaultConstructorMarker)null);
          }

          static {
             new Demo62.Holder();
          }
       }


       public static final class Companion {

          public final Demo62 getInstance() {
             return Demo62.instance;
          }

          private Companion() {
          }

          public Companion(DefaultConstructorMarker $constructor_marker) {
             this();
          }
       }


 */