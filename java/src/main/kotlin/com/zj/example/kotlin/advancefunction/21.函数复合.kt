package com.zj.example.kotlin.advancefunction


/**
 * Created by zhengjiong
 * date: 2017/9/24 21:19
 */

fun main(args: Array<String>) {
    /**
     * 1.普通调用的方式:
     */
    println(add5(multiplyBy2(1)))

    /**
     * 2.使用复合函数的形式, add5和multiplyBy2必须是匿名函数不能是普通函数,不然会报错
     */

    val add5AndMultiplyBy2 = add5.andThen(multiplyBy2)
    println(add5AndMultiplyBy2(1))

    //val add5AndMultiplyBy2 = add5 andThen multiplyBy2
    //add5AndMultiplyBy2(1)


    val and5ThenToString = add5 andThenToString toString
    println(and5ThenToString(1))//输出"6"
}

//fun add5(x: Int) = x + 5
val add5 = { x: Int -> x + 5 }

//fun multiplyBy2(x: Int) = x * 2
val multiplyBy2 = { x: Int -> x * 2 }

val toString = { x: Int -> "\"" + x.toString() + "\"" }

/**
 * 1.只实用于Int型的符合函数
 *
 * Function1<Int, Int>.andThen相当于是给Function1扩展一个andThen函数,传入一个函数也就是multiplyBy2
 *
 * val add5AndMultiplyBy2 = add5.andThen(multiplyBy2)
 * add5AndMultiplyBy2(1)
 * 下面的this代表add5, action就是multiplyBy2, 传入的1就是x
 *
 */
fun Function1<Int, Int>.andThen(action: Function1<Int, Int>): Function1<Int, Int> {
    return fun(x: Int): Int {
        return action.invoke(this.invoke(x))
    }
}

/**
 * 2.适用于传入Int返回一个String的类型
 * Function1<Int, Int>代表要给这种类型的函数扩展函数, 也就是给add5扩展函数, toString是不会有扩展函数的因为类型不一样
 */
infix fun Function1<Int, Int>.andThenToString(action: Function1<Int, String>): Function1<Int, String> {
    /*return {it:Int->
        action.invoke(this.invoke(it))
    }*/
    return fun(x: Int): String {
        return action.invoke(this.invoke(x))
    }
}

/**
 * 3.各种类型都支持
 * action:Function1<P2, R>,这里用P2是因为要实用前面Function1<P1, P2>的返回值, 前面返回值是P2,
 * 所以这里传入给action的参数也就是P2,
 */
infix fun <P1, P2, R> Function1<P1, P2>.andThenToStringX(action: Function1<P2, R>): Function1<P1, R> {
    /**
     * 因为返回类型是: Function1<P1, R>, 所以这里也是P1和R
     */
    return fun(x: P1): R {
        return action.invoke(this.invoke(x))
    }
}

/**
 * 4.把3.用lambda表达式来写,后面用=等号和lambda相连接
 */
infix fun <P1, P2, R> Function1<P1, P2>.simpleAddAndThen(action: (P2) -> R): (P1) -> R = { x: P1 ->
    action.invoke(this.invoke(x))
}

/**
 * 5.还可以把4.再简写
 * 去掉simpleAddAndThen2函数的返回值类型,lambda表达式作为返回的类型, lambda表达式就告诉了传入参数和返回类型
 */
infix fun <P1, P2, R> Function1<P1, P2>.simpleAddAndThen2(action: (P2) -> R) = { x: P1 ->
    println("x" + x)
    action.invoke(this.invoke(x))
}

/**
 * compose和andThen执行顺序刚好相仿:
 * andThen是:g(f(x))
 * compose是:f(g(x))
 */
infix fun <P1, P2, R> Function1<P2, R>.composeAddAndThen(action: (P1) -> P2) = { x: P1 ->
    this.invoke(action.invoke(x))
}