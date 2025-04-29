package com.zj.example.kotlin.shengshiyuan.helloworld


/**
 * “带接收者的函数类型（如 T.() -> Unit）定义了隐式接收者的作用域，
 * 而隐式接收者机制则在该作用域内让 this 可省略，使代码更简洁。”​​
 *
 * Apply和with也是用的这个原理
 * CreateTime: 2024-05-08 20:09:58
 * @author 郑炯
 */

fun main() {
    val x = 1
    //报错, 找不到这个方法,因为扩展方法定义在IntMultiplier内部
    //x.multiply()

    val intMultiplier = IntMultiplier()
    //报错, 这样会找不到这个方法, 因为扩展函数这个这个成员方法冲突了
    //intMultiplier.multiply()

    /**
     * intMultiplier.multiply()
     * 报错, 这样会找不到这个方法, 因为这个方法是扩展函数
     * kotlin采取的方法是创建一个函数,并且要给这个函数类型的参数设置一个receiver的类型(也就是带接者的函数类型的参数)
     * Apply和with也是用的这个原理
     */
    //这里有一个隐式的参数this:IntMultiplier,所以就叫Implicit receiver(隐式接收者)Apply和with也是用的这个原理
    intMultiplier.runAsOuter {
        //这里的lambda表达式就是再IntMultiplier作用域中, 所以可以直接调用IntMultiplier的成员方法
        3.multiply()
    }

    intMultiplier.runAsOuter2 {
        //这里的lambda表达式就是再IntMultiplier作用域中, 所以可以直接调用IntMultiplier的成员方法
        3.multiply()
    }

    intMultiplier.runAsOuter {
        //这里的lambda表达式就是再IntMultiplier作用域中, 所以可以直接调用IntMultiplier的成员方法
        3.runAsOuter {
            multiply()
        }
    }

    intMultiplier.runAsOuter {
        //这里的lambda表达式就是再IntMultiplier作用域中, 所以可以直接调用IntMultiplier的成员方法
        runAsInt(3) {
            multiply()
        }
    }
    intMultiplier.runAsOuter2 {
        //这里的lambda表达式就是再IntMultiplier作用域中, 所以可以直接调用IntMultiplier的成员方法
        //runAsInt是包级函数
        runAsInt(3) {
            multiply()
        }
    }

    intMultiplier.apply {
        with(3) {
            multiply()
        }
    }
}

class IntMultiplier(var time: Int = 2) {
    /**
     * 这个方法即是Int的扩展方法,但是是再IntMultiplier内部定义的, 所以只有在IntMultiplier内部才可以被使用,
     * 可以使用隐式接收者(implicit receiver)绕过这个限制
     */
    fun Int.multiply() = this * time


    fun test1() {
        3.multiply()
    }

    //这个函数的参数是一个带receiver的类型, 也就是带接者的函数类型的参数
    //Apply和with也是用的这个原理
    fun runAsOuter(block: IntMultiplier.() -> Unit){
        //这里可以直接调用block, 因为是再IntMultiplier类的内部调用
        block()
    }
}

class A{
    fun runAsOuter(block: IntMultiplier.() -> Unit){
        /**
         * 重要:
         * 编译失败, 这里因为是再A类中所以没办法直接调用block
         *
         */
        //block()
        block.invoke(IntMultiplier())
    }
}

//也可以使用扩展函数的形式增加这个方法
fun IntMultiplier.runAsOuter2(block: IntMultiplier.() -> Unit){
    block()//这里相当于是this.block()
}

/**
 * 再增加一个Int的扩展函数,就可以让Int也可以这么实现
 * intMultiplier.runAsOuter {
 *      3.runAsOuter {
 *          multiply()
 *      }
 * }
 */
fun Int.runAsOuter(block: Int.() -> Unit){
    block()
}

/**
 * 也可以这样写, 然后就可以这样
 * intMultiplier.runAsOuter {
 *   //这里的lambda表达式就是再IntMultiplier作用域中, 所以可以直接调用IntMultiplier的成员方法
 *   //runAsInt是包级函数
 *   runAsInt(3) {
 *      multiply()
 *   }
 * }
 */
fun runAsInt(int:Int, block: Int.() -> Unit){
    int.block()
}