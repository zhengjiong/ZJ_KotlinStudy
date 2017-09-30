package com.zj.example.kotlin.advancefunction

/**
 *
 * CreateTime: 17/9/29  16:18
 * @author 郑炯
 */

fun main(vararg args: String) {
    var e = LetExample()
    /**
     * e.findPerson()不为空的时候执行let中的函数,
     * : LetExample.Person可以不写
     *
     * 这里let中的参数没返回值为unit的话可以用also, (看17.高阶函数-also.ket)
     */
    e.findPerson()?.let { person: LetExample.Person ->
        /**
         * 如果下面调用想省略person变量,可以用apply(14.高阶函数-apply.kt),和with(15.高阶函数-with.kt中的test1())
         */
        println(person.name)
        println(person.age)
        person.work()
    }

    /**
     * let源码:
     * public inline fun <T, R> T.let(block: (T) -> R): R = block(this)
     *
     * 查看源码得知let是一个扩展方法, 就目前调用者来说扩展的就是Person对象,
     * 所以传入的参数也是person对象, person对象是一个data class, 所以可以用
     * (name, age)这种形式来获取值, name就是component1, age就是component2
     */
    e.findPerson()?.let { (comonent1, comonent2) ->
        println(comonent1)
        println(comonent2)
    }
}


class LetExample {
    data class Person(val name: String, val age: Int){
        fun work(){
            println("$name work")
        }
    }


    fun findPerson(): Person? {
        return null
    }
}