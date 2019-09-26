package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2018/9/30  13:05
 * @author 郑炯
 */


// 注解 (annotation)
// 可以通过meta-annotation 元注解,可以给注解增加一些额外的数据


//@Target注解用于的目标
//AnnotationTarget.CLASS
//AnnotationTarget.FUNCTION
@Target(
        AnnotationTarget.CLASS, //用于类
        AnnotationTarget.FUNCTION, //用于方法
        AnnotationTarget.VALUE_PARAMETER, //值参数
        AnnotationTarget.EXPRESSION, //表达式
        AnnotationTarget.CONSTRUCTOR, //构造方法
        AnnotationTarget.PROPERTY_SETTER//set方法
)
//AnnotationRetention.SOURCE:只定义在源代码中
@Retention(AnnotationRetention.SOURCE)
//注解会生成在文档当中
@MustBeDocumented
annotation class MyAnnotation

fun main(vararg args: String) {

}

//给HelloKotlin66类使用MyAnnotation注解
@MyAnnotation
class HelloKotlin66 @MyAnnotation constructor(val x: Int) {

    var y: Int? = null
        @MyAnnotation set   // set方法

    @MyAnnotation
    fun method(@MyAnnotation a: Int): Int {

        //(10)就是一个表达式(expression)
        (@MyAnnotation 10)
        return 10
    }

}