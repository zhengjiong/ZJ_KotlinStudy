package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/11/26 20:16
 */


/**
 * companion object, 伴生对象(随着类的存在而存在),一个类中最多只能定义一个伴生对象
 *
 * java中的静态方法, 他并不属于他所在的类, 而是属于他所在的类的class对象
 * 在kotlin中, 与java不同的是, 类是没有static方法的.
 * 在大多数情况下, kotlin推荐的做法是使用包级别的函数来作为静态方法,
 * kotlin会将包级别的函数当做静态方法来看待.
 *
 * 注意:虽然伴生对象的成员看起来像是java中的静态成员,但是在运行期,他们依旧是真实对象的实例成员.
 * 在JVM上, 可以将伴生对象的成员真正生成为类的静态方法与属性, 这是通过@JvmStatic注解来实现的.
 * 伴生对象在编译后会生成一个静态内部类
 */
fun main(args: Array<String>) {
    var a1 = HelloKotlin15.MyTest.MyObject.a
    HelloKotlin15.MyTest.MyObject.method()//可以省略MyObject,直接中类名调用, 看下面

    //省略MyObject,直接调用
    var a2 = HelloKotlin15.MyTest.a//类似于静态属性
    HelloKotlin15.MyTest.method()//类似于静态方法, kotlin中没有静态方法


    //默认名字:Companion
    var a4 = HelloKotlin16.MyTest.Companion.a
    HelloKotlin16.MyTest.Companion.method()

    //省略名字,直接调用
    var a5 = HelloKotlin16.MyTest.a
    /**
     * 注意:
     * HelloKotlin16.MyTest.method(),这个会调用MyTest中Companion对象的method方法.
     * HelloKotlin17.MyTest.method(),这个会直接调用MyTest的method方法.因为method加了@JvmStatic,就会在编译的时候生成为静态方法
     * 两者在底层调用是存在明显的差别的,但是在使用的时候是察觉不到的!
     */
    HelloKotlin16.MyTest.method()
    HelloKotlin17.MyTest.method()

    //返回HelloKotlin15.MyTest.MyObject这个对象在运行期对应的java class
    //输出:class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin15$MyTest$MyObject
    //是一个内部类, 所以在最后编译成字节码的时候, 这个伴生对象会编译成一个内部类
    println(HelloKotlin15.MyTest.MyObject.javaClass)
}

class HelloKotlin15 {
    class MyTest {
        //这个MyObject可以省略掉
        //如果不提供伴生对象的名字, 编译器讲会提供一个默认是的名字:Companion
        companion object MyObject {
            var a: Int = 100

            fun method() {
                println("method invoked!")
            }
        }
    }
}

/**
 * 反编译步骤:
 * 移动到目录:ZJ_KotlinStudy\out\production\classes>下, 然后javap com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin16$MyTest
 * javap反编译后:
 * public final class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin16$MyTest {
     * public static final com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin16$MyTest$Companion Companion;//变量声明, 静态成员变量
     * public com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin16$MyTest();//构造方法
     * static {};//静态代码块
     * public static final int access$getA$cp();
     * public static final void access$setA$cp(int);
 * }
 *
 * 上面编译后并没有看到有method方法和a属性! 印证了这句话:
 * 虽然伴生对象的成员看起来像是java中的静态成员,但是在运行期,他们依旧是真实对象的实例成员.
 * a和method并不会成为MyTest的静态成员!
 */
class HelloKotlin16 {
    class MyTest {
        /**
         * 这个MyObject可以省略掉,就会使用默认的名字:Companion
         * 反编译得知该对象的类型是:
         * static final com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin16$MyTest$Companion,是一个静态成员变量
         */
        companion object {
            var a: Int = 100

            fun method() {
                println("method invoked!")
            }
        }
    }
}



class HelloKotlin17 {
    /**
     * 反编译步骤:
     * 移动到目录:ZJ_KotlinStudy\out\production\classes>下, 然后javap com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin16$MyTest
     * javap反编译后:
     *
     * public final class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin17$MyTest {
         * public static final com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin17$MyTest$Companion Companion;
         * public com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin17$MyTest();
         * static {};
         * public static int a; //加了@JvmField注解后, a属性变为静态成员变量
         * public static final void method(); //加了@JvmStatic注解后, method方法变为真正的静态方法
        }
     */
    class MyTest {
        /**
         * 这个MyObject可以省略掉,就会使用默认的名字:Companion
         * 反编译得知该对象的类型是:
         * static final com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin16$MyTest$Companion,是一个静态成员变量
         */
        companion object {
            @JvmField
            var a: Int = 100

            @JvmStatic
            fun method() {
                println("method invoked!")
            }
        }
    }
}
