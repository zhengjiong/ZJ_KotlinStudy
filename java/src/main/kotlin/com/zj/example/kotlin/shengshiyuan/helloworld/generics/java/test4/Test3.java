package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test4;

import java.util.List;

/**
 * CreateTime: 18/1/23  09:00
 *
 * @author 郑炯
 */
public class Test3 {
    class Box<T> {
        private List<T> items;

        public List<T> get() {
            return items;
        }

        public void set(List<T> items) {
            this.items = items;
        }

        public void getSet(Box<T> box) {
            //把items取出来,再放回去.
            box.set(box.get()); //success
        }
    }
}
