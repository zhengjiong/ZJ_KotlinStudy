package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/8  10:22
 * @author 郑炯
 */

/*
    1. object 可以作为变量的定义也可以是表达式
    2. object 匿名类可以继承并超越 Java 中匿名类而实现多个接口
    3. object 表达式当场实例化，但定义的 object 变量是延迟实例化的
    4. object 和 companion object 都可以为其取名也可以隐姓埋名
    5. object 匿名内部类甚至可以引用并更改局部变量
    6. companion object 甚至还可以被扩展
 */

/*
    1. OBJECT基本定义
        object 可以轻松实现 Kotlin 单例模式， 它可以定义在全局之中，也可以定义在类的内部。但是要注意几点：

        (1).object用做对象表达式, 定义后即刻实例化,
        (2).因此 object 不能有定义构造函数
        (3).定义在类内部的 object 并不能访问类的成员
        (4).对象声明是延迟初始化的,在首次访问的时候实例化

 */


class OutClass2 {
    val outParam = "outParam"

    //对象声明: 单例InnerObject1
    object InnerObject1 {
        val innerParam = "innerParam"
        fun innerFun() {

            //println(outParam)         //error,(3).定义在类内部的 object 并不能访问类的成员
        }
    }

    //对象表达式: 可以访问类的成员变量
    val a = object: Any() {
        fun print() {
            println(outParam)       //success,(3).定义在类内部的 对象表达式 可以访问类的成员
        }
    }

    companion object {
        @JvmStatic
        fun innerFun() {
            //println(outParam)           //error,(3).定义在类内部的 object 并不能访问类的成员
        }
    }
}

/*
    2. OBJECT作为表达式
        在 Android 开发中，我们经常会设置一个接口匿名类作为点击事件的参数： setOnClickListener(View.OnClickListener) ，
        这个时候在 Kotlin 中就可以使用 object 来表达那些匿名内部类。同时 object 相比 Java 更加强大，在用其表达内部类的时候有这几个注意点：

        (1).object 继承父类必须立刻传递父类构造参数
        (2).object 匿名类可以同时实现多个接口
        (3).object 匿名类作为参数并没有名字定义，但是可以为其定义一个变量名，如果实现多接口不能直接用类型推断，拗口吧，请看下面代码：
 */
class OutClass3 {

    interface MyInterface1
    interface MyInterface2
    open class MySuperClass(parameter: String)

    //对象声明
    object AnonymousSubClass : MySuperClass("abc"), MyInterface1, MyInterface2 {
        //do something...
    }

    val anonymousClass = AnonymousSubClass

    //对象声明
    object AnonymousClass : MyInterface1, MyInterface2 {

    }

    //对象表达式, 将实例化的匿名类赋值给anotherAnonymous
    val anotherAnonymous = object : MyInterface1 {

    }

    //对象表达式, 将实例化的匿名类赋值给againAnonymous
    val againAnonymous: MyInterface1 = object : MyInterface1, MyInterface2 {

    }
}

/*
    3. OBJECT可以访问非FINAL局部变量
        我们知道在 Java 中，内部类是不可以访问外部的非 final 成员变量的，也就是
        说：它不允许更改变量值！但是， Kotlin 的 object 可以。看代码：
 */

class OutClass4 {
    interface MyInterface {
        fun operateVariable()
    }

    interface MyInterface1

    class MyClass {
        fun operationWithInterface(anonymous: MyInterface) {
            anonymous.operateVariable()
        }

        init {
            var localVariable = 1
            this.operationWithInterface(object : MyInterface, MyInterface1 {
                override fun operateVariable() {
                    //object中可以访问外部类的变量, 而且还可以修改该变量的值, 和java完全不同
                    localVariable++
                }
            })

            //输出:localVariable = 2
            println("localVariable = $localVariable")
        }

    }
}


/*
    4. COMPANION OBJECT使用方法
        和 object 不同， companion object 的定义完全属于类的本身，所以 companion object 肯定是不能
        脱离类而定义在全局之中。它就像 Java 里的 static 变量，所以我们定义 companion object 变量的时候也一般会使用大写的命名方式。

        同时，和 object 类似，可以给 companion object 命名，也可以不给名字，这个时候它会有个默认的名字：
        Companion ，而且，它只在类里面能定义一次：

 */

class OutClass5 {
    companion object CompanionName {
        @JvmField
        val PARAMS = "params"

        @JvmStatic
        fun newInstance() = OutClass5()
    }

    fun test1() {
        //输出: true
        println(OutClass5.CompanionName.PARAMS == OutClass5.PARAMS)
    }
}

class OutClass6 {
    companion object {
        @JvmField
        val PARAMS = "params"
    }

    fun test1() {
        //输出: true
        println(OutClass6.Companion.PARAMS == OutClass6.PARAMS)
    }
}


/*
    5. 类名可作为接口参数传入
        和 object 还是一样， companion object 也可以实现接口，因为 companion object 寄
        生于类，甚至类还可以直接作为实现了相应得接口的参数形式传入，拗口，看代码：

 */
class OutClass7 {
    interface MyInterface {
        fun operateVariable()
    }

    fun operateClass(interfaceObject: MyInterface) {
        interfaceObject.operateVariable()
    }

    class InnerClass {
        companion object : MyInterface {
            override fun operateVariable() {
                println("operateVariable")
            }

        }
    }

    fun test1() {
        //下面两种写法都可以
        operateClass(InnerClass.Companion)
        operateClass(InnerClass)
    }
}

/*
    6. 扩展类的静态成员
        Kotlin 的扩展功能非常强大，是程序猿爱不释口且口口相传的实用特性之一。那么我们怎么扩展类的静
        态成员呢？这个时候当然是 companion object 派上用场的时刻了！

 */

class OutClass8 {
    companion object {
        const val INNER_PARAMETER = "param"
    }
}

fun main(args: Array<String>) {
    //给OutClass8中的Companion扩展一个方法
    fun OutClass8.Companion.operateVariable(){
        println("OutClass8 operateVariable")
    }

    //调用扩展方法
    OutClass8.Companion.operateVariable()
}