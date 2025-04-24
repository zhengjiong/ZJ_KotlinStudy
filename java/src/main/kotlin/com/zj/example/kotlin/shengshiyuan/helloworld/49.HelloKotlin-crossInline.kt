/**
 * inline、nolinline、crossinline
 *
 * inline: 通过内联 (即函数内容直插到调用处) 的方式来编译函数
 * noinline: 局部关掉这个优化，来摆脱不能把函数类型的参数当对象使用的限制
 * crossinline: 让内联函数里的函数类型的参数可以被间接调用，代价是不能在 Lambda 表达式里使用 return
 *
 * CreateTime: 2024-05-08 10:46:35
 * @author 郑炯
 */

fun runOnUiThread(action: () -> Unit) {

}

fun main(vararg args: String) {
    val obj = HelloKotlin_CrossInline()

    obj.hello {
        println("emm")
        //lambda表达式里不允许使用直接使用return, 除非这个lambda是内联函数的参数
        //这里return不是直接结束hello函数,而是hello外层的函数
        return
    }

    obj.hello2 {
        println("emm")
        /**
         * 当内联函数的lambda参数在函数内部是间接调用的时候lambda里面的return会无法按照预期的行为进行工作.
         *
         * 内联函数里被crossinline修饰的函数类型的参数将不再享有lambda表达式可以使用return的福利,直接不让直接使用return
         */
        //return
    }
}

class HelloKotlin_CrossInline {

    inline fun hello(postAction: () -> Unit) {
        println("hello")
        postAction()
    }

    /**
     * 当内联函数的lambda参数在函数内部是间接调用的时候lambda里面的return会无法按照预期的行为进行工作.
     *
     * 内联函数里的函数类型的参数不允许这种间接的调用, 如果非要这样 就使用crossinline,
     * 加上crossinline后就会解除这个限制,从而就可以对它进行间接调用了
     */
    inline fun hello2(crossinline postAction: () -> Unit) {
        runOnUiThread{
            println("hello2")
            postAction()
        }
    }

    inline fun fetchData(crossinline onSuccess: (String) -> Unit, crossinline onError: (Throwable) -> Unit) {
        // 模拟异步操作（比如网络请求）
        Thread {
            try {
                val data = "Data loaded"
                onSuccess(data) // ✅ 使用crossinline或者noinline都可以,最好是用crossinline
            } catch (e: Exception) {
                onError(e) // ✅ 使用crossinline或者noinline都可以,最好是用crossinline
            }
        }.start()
    }
}
