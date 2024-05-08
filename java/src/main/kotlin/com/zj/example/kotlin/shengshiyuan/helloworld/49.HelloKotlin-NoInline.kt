/**
 *
 * CreateTime: 2024-05-08 10:46:35
 * @author 郑炯
 */

fun main(vararg args: String) {
    val obj = HelloKotlin_NoInline()

    obj.hello({
        println("emm")
    }, {
        println("bye")
    })
}

class HelloKotlin_NoInline {

    /**
     * 当一个函数被内联之后, 他内部的那些函数类型参数就再也不是对象了
     * 所以下面return返回这个不是对象的变量就会编译不过,
     * 添加noinline后, 这个postAction参数就不会参与内联了,也就是还是之前的函数类型的对象,所以可以被返回
     */
    inline fun hello(preAction: () -> Unit, noinline postAction: () -> Unit): () -> Unit {
        preAction()
        println("hello")
        postAction()
        return postAction
    }

}
