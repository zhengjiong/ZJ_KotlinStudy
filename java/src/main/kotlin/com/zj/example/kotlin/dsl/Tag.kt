package com.zj.example.kotlin.dsl

/**
 * Created by zhengjiong
 * date: 2017/9/30 17:31
 */


open class Tag(val name: String) : Node {

    //子节点
    val children = ArrayList<Node>()

    //属性
    val properties = HashMap<String, String>()

    /**
     * 只有Tag作用域中的字符串才有这个扩展函数
     */
    operator fun String.invoke(value: String) {
        /**
         * "id"("zj")
         *
         * this代表调用该方法的对象, 比如"id"
         *
         */
        //
        properties[this] = value
    }

    /**
     * 这里的invoke2传入的参数并不是扩展函数, 所以
     */
    fun String.invoke2(action: (Tag) -> Unit) {
        children.add(Tag(this).apply {
           action.invoke(this)
        })
    }

    /**
     * 这里也必须使用Tag.(),扩展函数, 才能让block运行在下面Tag(this)的作用域当做, 作用域就是
     * Tag(this)出来的新tag
     */
    operator fun String.invoke(block: Tag.() -> Unit) {
        /**
         * this@Tag代表Tag这个对象, 后面的this代表String,
         */
        this@Tag.children.add(Tag(this).apply(block))
        //this@Tag.children.add(Tag(this@invoke).apply(block))
        //children.add(Tag(this).apply(block))//也可以不用写this直接这样写
        //this.children.add(Tag(this).apply(block))//这样是错误的,this代表String
    }

    //unaryPlus对应+号
    operator fun String.unaryPlus(){
        //这里可以不用加this
        this@Tag.children.add(StringNode(this))
    }

    operator fun plus(node: Node) {
        children.add(node)
    }

    //<html id="id" style="" /> <head> </head><body> </body></html>
    override fun render(): String {
        return StringBuilder()
                .append("<$name")
                //这里只有一个参数可以省略,使用it即可
                .let { sb: StringBuilder ->
                    if (!this.properties.isEmpty()) {
                        sb.append(" ")
                        //property也可以省略, 下面就用it代替
                        this.properties.forEach { property ->
                            sb.append(property.key)
                                    .append("=\"")
                                    .append(property.value)
                                    .append("\"")
                                    .append(" ")
                        }
                    }
                    sb//let的返回值
                }
                .append(">")
                //下面是子节点
                .let { sb ->
                    /**
                     * 这里可以用下面的形式简写
                     */
                    /*children.map { node: Node ->
                        node.render()
                    }.forEach {
                        sb.append(it)
                    }*/


                    /**
                     * 类名::方法()这种形式, 会默认传递一个参数, 也就是map传入的参数it;
                     * 重要: 后面没有用forEach而是用map的原因是如果想用reference这种方式来写的话,
                     * 参数要匹配才行, forEach传入的参数是(T) -> Unit, 而append传入的
                     * 参数类型是(String)->StringBuilder,所以不匹配, 用map是为了想要有
                     * 返回值,而不是为了转换!!
                     */
                    children.map(Node::render).map(sb::append)
                    //children.map(Node::render).map(sb::append)
                    sb
                }

                .append("</$name>")
                .toString()
    }

}