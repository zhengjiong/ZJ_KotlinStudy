package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/15 12:07
 */


private abstract class AbstractA2 {
    //加了open就可以被子类重写
    open lateinit var arg1: String
}

private interface InterfaceA2 {
    var arg2: Int//不需要加open, 默认就是open的
}

private interface InterfaceB2 {

}

/**
 * 继承AbstractA,并实现InterfaceA和InterfaceB接口,
 * 只需要重写接口中的属性
 */
private class AImpl2(override var arg2: Int) : AbstractA2(), InterfaceA2, InterfaceB2 {

}

/**
 * 也可以重写抽象类的属性,前提是抽象类中的属性是open的
 */
private class AImpl3(override var arg1: String, override var arg2: Int) : AbstractA2(), InterfaceA2, InterfaceB2 {

}

/**
 * 也可以重写抽象类的属性,前提是抽象类中的属性是open的
 */
private class AImpl4(override var arg2: Int) : AbstractA2(), InterfaceA2, InterfaceB2 {
    override lateinit var arg1: String
}