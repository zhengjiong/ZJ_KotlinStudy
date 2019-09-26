package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test8;

/**
 * CreateTime: 18/7/18  13:10
 *
 * @author 郑炯
 */
public interface BiFunction<T1, T2, R> {

    /**
     * Calculate a value based on the input values.
     *
     * @param t1 the first value
     * @param t2 the second value
     * @return the result value
     * @throws Exception on error
     */
    R apply(T1 t1, T2 t2) throws Exception;
}
