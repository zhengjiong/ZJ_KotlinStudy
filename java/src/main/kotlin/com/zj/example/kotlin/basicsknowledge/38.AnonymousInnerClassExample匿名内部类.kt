package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/22  08:52
 * @author 郑炯
 */


fun main(vararg args: String) {
    var view = View()

    //匿名内部类必须使用object关键字
    view.clickListener = object : OnClickListener {
        override fun click(view: View) {
            println("click")
        }
    }

    view.clickListener?.click(view)


    /**
     * kotlin中的匿名内部类还可以实现一个接口同时还可以继承一个父类
     */
    view.clickListener = object : AbsClass(), OnClickListener {
        override fun test() {

        }

        override fun click(view: View) {

        }

    }

    /**
     * 对象表达式
     * https://hltj.gitbooks.io/kotlin-reference-chinese/content/txt/object-declarations.html#对象表达式
     */
    var listener: OnClickListener = object : OnClickListener {
        override fun click(view: View) {

        }
    }

    /**
     * 如果我们只需要“一个对象而已”，并不需要特殊超类型，那么我们可以简单地写:
     */
    var listener2 = object {
        var x: Int = 1
        var y: Int = 2
    }
    println(listener2.x)
    println(listener2.y)



}

class View {
    var clickListener: OnClickListener? = null

}

interface OnClickListener {
    fun click(view: View)
}

abstract class AbsClass {
    abstract fun test();
}


/**
 * 请注意，匿名对象可以用作只在本地和私有作用域中声明的类型。如果你使用匿名对象作为公有函数的返回类
 * 型或者用作公有属性的类型，那么该函数或属性的实际类型会是匿名对象声明的超类型，如果你没有声明任何
 * 超类型，就会是 Any。在匿名对象中添加的成员将无法访问(比如pubFoo中的y)
 */
class AA{

    // 私有函数，所以其返回类型是匿名对象类型
    private fun foo() = object{
        val x = 0
    }

    // 公有函数，所以其返回类型是 Any
    fun pubFoo() = object {
        val y = "y"
    }


    fun bar(){
        val x1 = foo().x
        //val x2 = pubFoo().y// 错误：未能解析的引用“y”
    }
}