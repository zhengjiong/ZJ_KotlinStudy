package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/15 12:04
 */

private abstract class AbstractA {

}

private interface InterfaceA {

}

private interface InterfaceB {

}

/**
 * 继承AbstractA,并实现InterfaceA和InterfaceB接口
 */
private class AImpl : AbstractA(), InterfaceA, InterfaceB {

}