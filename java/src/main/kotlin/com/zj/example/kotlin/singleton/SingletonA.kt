package com.zj.example.kotlin.singleton

/**
 * Created by zhengjiong
 * date: 2019/6/4 21:19
 */

/*

object Instance init 1
SingletonA init 1
TestA also null
TestA init1
TestA init2
-----------------TestA constructor
null
b
-----------------TestA constructor
SingletonA init 2
object Instance init 2
p1-com.zj.example.kotlin.singleton.TestA@3764951d
p2-null
-----------------printA-----------------
com.zj.example.kotlin.singleton.SingletonA@4b1210ee
null
-----------------printA-----------------

 */
fun main(args: Array<String>) {
    //println(SingletonA.Instance.instance.testA.b)
    println("p1-" + SingletonA.Instance.instance.testA)
    println("p2-" + SingletonA.Instance.instance.testA.singletonA)
    SingletonA.Instance.instance.testA.printA()
}

class SingletonA {
    init {
        println("SingletonA init 1")
    }

    /**
     * 该Instantce对象会被编译成一个静态内部类: public static final class Instance
     * 会在构造方法第一行代码把自己(this)赋值给自己的一个静态变量保存, 之后按顺序执行
     * 看最底部反编译后的代码.
     */
    object Instance {
        init {
            println("object Instance init 1")
        }

        //@JvmStatic
        val instance: SingletonA = SingletonA()

        /*@JvmStatic
        val instance2: SingletonA by lazy {
            SingletonA()
        }*/
        init {
            println("object Instance init 2")
        }
    }

    val testA: TestA = TestA()
    init {
        println("SingletonA init 2")
    }

    val name: String = "SingletonA"
}

class TestA {
    //这里获取SingletonA.Instance.instance是为null, 因为SingletonA的构造方法还没有执行完成
    val singletonA = SingletonA.Instance.instance.also {
        println("TestA also $it" )//TestA also null
    }
    //val a2:SingletonA? = SingletonA.Instance.instance2
    val b = "b"

    init {
        println("TestA init1")
    }

    constructor() {
        println("-----------------TestA constructor")
        println(this.singletonA)//null
        //println(this.a2)
        println(this.b)//null
        println("-----------------TestA constructor")
    }

    init {
        println("TestA init2")
    }

    fun printA() {
        println("-----------------printA-----------------")
        println(SingletonA.Instance.instance)//不为null
        //println(SingletonA.Instance.instance2)
        println(singletonA)//null
        //println(a2)

        println("-----------------printA-----------------")
    }
}



/*

    public static final class Instance {
      @NotNull
      private static final SingletonA instance;
      public static final SingletonA.Instance INSTANCE;

      @NotNull
      public final SingletonA getInstance() {
         return instance;
      }

      private Instance() {
         INSTANCE = (SingletonA.Instance)this;//保存自己到静态变量中
         String var1 = "object Instance init 1";
         System.out.println(var1);
         instance = new SingletonA();
         var1 = "object Instance init 2";
         System.out.println(var1);
      }

      static {
         new SingletonA.Instance();
      }
   }


 */