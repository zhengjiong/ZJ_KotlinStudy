package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/8  17:39
 * @author 郑炯
 */

/**
 * 必须要open才可以被继承, 不写默认是final
 */
open class Animal2(open val name:String) {
}

/**
 *  这里name不能加val或者var, 不然会提示需要加override字段,
 *  因为加了val或者var就相当于给Cat2加了一个字段, 所以如果要
 *  重写父类的字段需要加override, (见Cat3)
 */
class Cat2(name: String, val age: Int) : Animal2(name) {

}
//重写父类的字段需要加override, (见Cat3)
class Cat3(override val name: String, val age: Int) : Animal2(name) {

}

