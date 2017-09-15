package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/15 12:07
 */


private abstract class AbstractA2 {
    lateinit var arg1: String
}

private interface InterfaceA2 {
    var arg2: Int
}

private interface InterfaceB2 {

}

/**
 * 继承AbstractA,并实现InterfaceA和InterfaceB接口,
 * 只需要重写接口中的属性
 */
private class AImpl2(override var arg2: Int) : AbstractA2(), InterfaceA2, InterfaceB2 {

}