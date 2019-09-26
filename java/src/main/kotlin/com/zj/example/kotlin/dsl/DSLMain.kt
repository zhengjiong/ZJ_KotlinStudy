package com.zj.example.kotlin.dsl

/**
 * Created by zhengjiong
 * date: 2017/9/30 23:41
 */

fun main(vararg args: String) {


    //test1()
    //test2()
    //test3()
    test4()
    test5()
    test6()
    test7()
}

/**
 * 1.未精简的写法
 * 输出:
 * <html id="zj" ><head></head></html>
 */
private fun test1() {
    Tag("html").apply {
        properties["id"] = "zj"
        children.add(Tag("head"))

    }.render().let(::println)
}

/**
 * 定义了一个html方法来精简代码
 */
private fun test2() {
    html {
        //因为是扩展函数, 所以在html的作用域当中
        properties["id"] = "zj"
        children.add(Tag("head"))
    }.render().let(::println)
}


private fun test3() {
    html {
        /*
         * Tag中定义了这个方法:
         * operator fun String.invoke(value: String),所以这里可以用
         * 字符串("")
         */
        "id"("zj")
        children.add(Tag("head"))
    }.render().let(::println)
}

/**
 * 输出:
 * <html id2="htmlId" id="zj" ><head id="headId" ></head></html>
 */
private fun test4() {
    html {
        "id"("zj")
        "head".invoke2 { head: Tag ->
            head.properties["id"] = "headId"
            //这里如果这样写的话, 作用域其实是在html中, "id2"会覆盖上面html的id
            "id2"("htmlId")
        }
    }.render().let(::println)
}

/**
 * 输出:
 * <html id="zj" ><head id="headId" ></head></html>
 */
private fun test5(){
    html {
        "id"("zj")
        "head"{
            "id"("headId")
        }
    }.render().let(::println)
}

/**
 * 输出:
 * <html id="zj" ><head id="headId" ></head><a href="www.baidu.com" >百度</a></html>
 */
private fun test6(){
    html {
        "id"("zj")
        "head"{
            "id"("headId")
        }
        "body"{
            "a"{
                "href"("www.baidu.com")
                +"百度"
            }
        }
    }.render().let(::println)
}

/**
 * 输出:
 * <html id="zj" ><head id="headId" ></head><body id="bodyId" class="bodyClass" ><a href="www.baidu.com" >百度</a></body></html>
 */
private fun test7(){
    html {
        "id"("zj")
        head{
            "id"("headId")
        }
        body{
            id = "bodyId"
            `class` = "bodyClass"
            "a"{
                "href"("www.baidu.com")
                +"百度"
            }
        }
    }.render().let(::println)
}