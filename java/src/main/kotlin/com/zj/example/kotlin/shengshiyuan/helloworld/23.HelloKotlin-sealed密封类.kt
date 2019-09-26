package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/12/24 15:27
 */

/**
 * 密封类(sealed class)
 * 1.密封类描述的是一种受限制的类的层次结构,换句话说就是一种父类与子类之间的一种关系,然和这种
 * 关系不是说可以随意的去定义的,它是一种受限制的,对于密封类中的某一个值来说, 它所属的类型是受限的那几种类型之一.
 * 2.当某一个值它可以拥有一个受限制的集合当中类型其中之一,但是呢不能是其他任何一种类型,那么他们就是密封类
 * 3.密封类很类似枚举,但是和枚举又是不一样的:
 *   (1)所谓枚举就表示一个类的值和名字是固定的
 * 4.是枚举类型的一种扩展
 * 5.密封类的子类可以有多个,子类的实例也可以有多个
 * 6.密封类和它的直接子类必须定义在同一个文件当中
 * 7.密封类本身是抽象的,所以不能直接实例化一个密封类
 * 8.密封类的构造方法是私有的, 不允许提供非私有的构造方法
 */

fun main(args: Array<String>) {
    println(HelloKotlin23().calculate(1, 2, Add()))
}

class HelloKotlin23 {
    /**
     * 因为使用的是sealed密封类,而且这个密封类只有两个只能, 并且when中已经包含了所有密封类子类的判断,所以这样when不需要写else.
     * 如果把Calculator前面的sealed改为open, 就可以看到报错:add necessary else branch
     */
    fun calculate(x: Int, y: Int, cal: Calculator) =
            when (cal) {
                is Add -> x + y
                is Subtract -> x - y
            }

}

//计算器
sealed class Calculator

//加法操作
class Add : Calculator()

//减法操作
class Subtract : Calculator()