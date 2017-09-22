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
    view.clickListener = object : AbsClass(), OnClickListener{
        override fun test() {

        }

        override fun click(view: View) {

        }

    }

}

class View {
    var clickListener: OnClickListener? = null

}

interface OnClickListener {
    fun click(view: View)
}

abstract class AbsClass{
    abstract fun test();
}