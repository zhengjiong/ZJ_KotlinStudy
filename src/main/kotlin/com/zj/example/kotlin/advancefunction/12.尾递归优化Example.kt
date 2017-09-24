package com.zj.example.kotlin.advancefunction

/**
 * 尾递归优化(加上tailrec关键字), 可以防止StackOverflow
 * Created by zhengjiong
 * date: 2017/9/24 10:06
 */

/**
 * 链表类
 */
data class ListNode(val value: Int, val next: ListNode?)

/**
 * 查找一个节点
 * tailrec 尾递归优化
 */
tailrec fun findNode(headNode: ListNode?, value: Int): ListNode? {
    headNode ?: return null
    if (value == headNode.value) {
        return headNode
    }
    //调用自身时候没有其他任何操作, 就叫做尾递归!
    return findNode(headNode.next, value)
}

/**
 * 阶乘, 因为不是尾递归,所以不能加tailrec优化
 */
fun factorial(n: Long): Long {
    //不是尾递归, 因为调用自身之后还进行了一个乘法运算
    return n * factorial(n - 1)
}