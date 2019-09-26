package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  15:10
 * @author 郑炯
 */


fun main(args: Array<String>) {
    Demo5.Demo5Child("123")
}

/*
    Demo5 init 1
    java.lang.Object@3764951d
    Demo5 init 2
    Demo5 constructor
    Demo5Child init 1
    childA
    Demo5Child init 2

 */
open class Demo5 {
    init {
        println("Demo5 init 1")
    }

    var a = "a"
    var c = Any().also(::println)

    constructor(x: String) {
        println("Demo5 constructor")
    }


    init {
        println("Demo5 init 2")
    }


    class Demo5Child(childX: String) : Demo5(childX) {
        init {
            println("Demo5Child init 1")
        }

        var childA = "childA".also(::println)

        init {
            println("Demo5Child init 2")
        }
    }
}


/*
    反编译java后的代码
    public Demo5(@NotNull String x) {
      super();
      String var2 = "Demo5 init 1";
      System.out.println(var2);
      this.a = "a";
      Object var7 = new Object();
      System.out.println(var7);
      this.c = var7;
      var2 = "Demo5 init 2";
      System.out.println(var2);
      var2 = "Demo5 constructor";
      System.out.println(var2);
   }

    public static final class Demo5Child extends Demo5 {
      @NotNull
      private String childA;

      public Demo5Child(@NotNull String childX) {
         Intrinsics.checkParameterIsNotNull(childX, "childX");
         super(childX);
         String var2 = "Demo5Child init 1";
         System.out.println(var2);
         var2 = "childA";
         System.out.println(var2);
         this.childA = var2;
         var2 = "Demo5Child init 2";
         System.out.println(var2);
      }
   }


 */