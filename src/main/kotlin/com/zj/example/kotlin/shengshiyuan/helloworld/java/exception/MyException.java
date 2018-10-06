package com.zj.example.kotlin.shengshiyuan.helloworld.java.exception;

import java.io.IOException;

/**
 * Created by zhengjiong
 * date: 2018/10/6 17:22
 */
public class MyException {

    public void test1() throws IOException{
        throw new IOException("IO异常");
    }
}
