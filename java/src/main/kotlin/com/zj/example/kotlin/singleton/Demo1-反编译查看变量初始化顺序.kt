package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  14:36
 * @author 郑炯
 */


/*
    public final class Demo1 {
       @NotNull
       private Demo1.A a1 = new Demo1.A();
       @NotNull
       private Demo1.A a3 = new Demo1.A();
       @NotNull
       private final List list1;
       @NotNull
       private String aStr1;
       private int int1;
       @NotNull
       private Demo1.A a2;
       @NotNull
       private Demo1.A a4;
       @NotNull
       private final List list2;
       @NotNull
       private String aStr2;
       private int int2;

       public Demo1() {
          List var3 = (List)(new ArrayList());
          this.list1 = var3;
          this.aStr1 = "aStr1";
          this.int1 = 1;
          String var1 = "init";
          System.out.println(var1);
          this.a2 = new Demo1.A();
          this.a4 = new Demo1.A();
          var3 = (List)(new ArrayList());
          this.list2 = var3;
          this.aStr2 = "aStr2";
          this.int2 = 2;
       }
    }
 */
class Demo1 {
    /**
     * a1和a3, 在init的上面, 反编译成java是这样
     * private Demo1.A a1 = new Demo1.A();
     * private Demo1.A a3 = new Demo1.A();
     *
     * a2和a4, 在init的下面, 反编译成java后其实是在构造方法中初始化的
     */
    var a1 = A()
    var a3 = A()
    val list1 = mutableListOf<String>()
    var aStr1 = "aStr1"
    var int1 = 1

    init {
        println("init")
    }

    var a2 = A()
    var a4 = A()
    val list2 = mutableListOf<String>()
    var aStr2 = "aStr2"
    var int2 = 2

    class A {

    }
}
