package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test4;

import java.util.ArrayList;
import java.util.List;

/**
 * CreateTime: 18/1/23  09:13
 * List<?> list3 等价于 List<? extends Object> list3
 * Box<?> box 等价于 Box<? extends Object> box
 * 1.有界通配符: <? extends T>, <? super T>
 * 2.无界通配符: <?>
 * 3.类型参数:   <T>
 *
 * 无界通配符“<?>”
 *
 * @author 郑炯
 */

//无界通配符“<?>”
public class Test4 {
    /**
     * List<?> list3 等价于 List<? extends Object>
     *
     * 但List<?>这个写法非常坑。因为，这时候通配符会捕获具体的String类型，但编译器不叫它String，
     * 而是起个临时的代号，比如”CAP#1“。所以以后再也不能往list里存任何元素，包括String。
     * 唯一能存的就是null。
     */
    public static void main(String[] args) {
        List<?> list = new ArrayList<String>();
        //list.add("hello");    //error
        //list.add(111);        //error
        list.add(null);         //success
    }

    static class Box<T> {
        private List<T> items;

        public List<T> get() {
            return items;
        }

        public void set(List<T> items) {
            this.items = items;
        }

        /**
         * Test3.Box<?> box 等价于 Test3.Box<? extends Object> box
         * 原因和前面一样，通配符box<?>.set()的参数类型被编译器捕获，命名为CAP#1，
         * 和box<?>.get()返回的Object对象无法匹配。
         *
         * 解决方法，是要给getSet()方法写一个辅助函数，具体原理可以去查《Java核心技术-卷1》
         * 泛型这章，或者《Java编程思想》。都有讲。
         */
        public void getSet(Test3.Box<?> box) {
            //box.set(box.get());   //error
            helper(box);        //SUCCESS
        }

        public <V> void helper(Test3.Box<V> box){
            box.set(box.get()); //success
        }
    }
}
